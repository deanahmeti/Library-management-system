package Library.Management.System;

import Library.Management.System.repository.BookCopyRepository;
import Library.Management.System.repository.BookRepository;
import Library.Management.System.repository.LoanRepository;
import Library.Management.System.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.CookieManager;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Year;
import java.util.concurrent.CompletableFuture;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
        "spring.datasource.url=jdbc:h2:mem:librarytest;DB_CLOSE_DELAY=-1",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false",
        "spring.h2.console.enabled=false"
})
class LibraryManagementApplicationTests {
    @LocalServerPort
    private int port;

    @Autowired private BookRepository books;
    @Autowired private BookCopyRepository copies;
    @Autowired private MemberRepository members;
    @Autowired private LoanRepository loans;

    private final HttpClient browser = HttpClient.newBuilder().cookieHandler(new CookieManager()).build();

    @Test
    void bookFormsValidateAndCatalogRemainsSearchable() throws Exception {
        assertThat(get("/").body()).contains("Library Management System", "/inventory", "/members", "/loans");
        assertThat(get("/library.css").statusCode()).isEqualTo(200);
        assertThat(get("/books/edit/9223372036854775807").statusCode()).isEqualTo(404);
        assertThat(post("/books/update/9223372036854775807", "title=").statusCode()).isEqualTo(404);

        var invalid = post("/books/add", "title=&author=&isbn=&publicationYear=" + Year.now().plusYears(1));
        assertThat(invalid.statusCode()).isEqualTo(200);
        assertThat(invalid.body()).contains("Title is required.", "Author is required.", "ISBN is required.",
                "Publication year cannot be in the future.");
        assertThat(post("/books/add", "title=Bad&author=A&isbn=invalid-year&publicationYear=abc").body())
                .contains("Enter a whole number for publication year.");

        assertRedirect(post("/books/add", "title=Ocean+Atlas&author=Smith&isbn=atlas"), "/books");
        long id = books.findByTitleContainingIgnoreCase("Ocean Atlas").getFirst().getId();
        assertThat(get("/books?keyword=oCEAn").body()).contains("Ocean Atlas");
        assertThat(get("/books?keyword=SMITH").body()).contains("Ocean Atlas");
        assertThat(get("/books?keyword=unmatched-atlas").body()).contains("No books found.");
        assertThat(post("/books/add", "title=Duplicate&author=A&isbn=atlas").body())
                .contains("A book with this ISBN already exists.");

        assertThat(get("/books/edit/" + id).body()).contains("Ocean Atlas");
        assertThat(post("/books/update/" + id,
                "title=New+Atlas&author=Smith&isbn=atlas&publicationYear=" + Year.now().plusYears(1)).body())
                .contains("Publication year cannot be in the future.", "New Atlas");
        assertThat(books.findById(id).orElseThrow().getTitle()).isEqualTo("Ocean Atlas");

        assertRedirect(post("/books/update/" + id, "title=New+Atlas&author=Smith&isbn=atlas"), "/books");
        assertThat(get("/books").body()).contains("New Atlas");
        assertRedirect(post("/books/delete/" + id, ""), "/books");
        assertThat(books.findById(id)).isEmpty();
        assertThat(post("/books/delete/" + id, "").body()).contains("Book not found.");
    }

    @Test
    void staffCanManageInventoryAndMembersAndCompleteALoan() throws Exception {
        assertRedirect(post("/books/add", "title=Loan+Book&author=Author&isbn=loan-book"), "/books");
        long book = books.findByTitleContainingIgnoreCase("Loan Book").getFirst().getId();

        assertRedirect(post("/inventory/add", "bookId=" + book), "/inventory");
        long copy = copies.findAllByOrderByIdAsc().getLast().getId();
        assertThat(get("/inventory").body()).contains("Copy added.");
        assertRedirect(post("/inventory/add", "bookId=" + book), "/inventory");
        long unusedCopy = copies.findAllByOrderByIdAsc().getLast().getId();
        assertThat(get("/inventory").body()).contains("Loan Book", "Available");
        assertThat(post("/books/delete/" + book, "").body()).contains("This book cannot be deleted while it has copies.");
        assertRedirect(post("/inventory/delete/" + unusedCopy, ""), "/inventory");
        assertThat(get("/inventory").body()).contains("Copy deleted.");
        assertThat(copies.findById(unusedCopy)).isEmpty();

        assertThat(post("/members/add", "name=Taylor&email=invalid").body()).contains("Enter a valid email address.");
        assertRedirect(post("/members/add", "name=Taylor&email=Taylor%40example.org"), "/members");
        long member = members.findAllByOrderByNameAsc().getFirst().getId();
        assertThat(get("/members/edit/" + member).body()).contains("taylor@example.org");
        assertThat(post("/members/add", "name=Another&email=TAYLOR%40example.org").body())
                .contains("A member with this email already exists.");
        assertRedirect(post("/members/update/" + member, "name=Taylor+Lee&email=taylor%40example.org"), "/members");
        assertThat(get("/members").body()).contains("Taylor Lee");
        assertRedirect(post("/members/add", "name=Unused&email=unused%40example.org"), "/members");
        long unusedMember = members.findAllByOrderByNameAsc().getLast().getId();
        assertRedirect(post("/members/delete/" + unusedMember, ""), "/members");
        assertThat(get("/members").body()).contains("Member deleted.");
        assertThat(members.findById(unusedMember)).isEmpty();

        assertThat(get("/loans").body()).contains("Loan Book", "Taylor Lee");
        String selection = "copyId=" + copy + "&memberId=" + member;
        // Submit with independent sessions so the database, rather than session state, arbitrates.
        CompletableFuture<HttpResponse<String>> first = HttpClient.newHttpClient().sendAsync(
                postRequest("/loans/checkout", selection), HttpResponse.BodyHandlers.ofString());
        CompletableFuture<HttpResponse<String>> second = HttpClient.newHttpClient().sendAsync(
                postRequest("/loans/checkout", selection), HttpResponse.BodyHandlers.ofString());
        assertRedirect(first.get(), "/loans");
        assertRedirect(second.get(), "/loans");

        var history = loans.findAllByOrderByIdDesc();
        assertThat(history).hasSize(1);
        var loan = history.getFirst();
        assertThat(loan.getDueDate()).isEqualTo(loan.getCheckoutDate().plusDays(14));
        assertThat(get("/loans").body()).contains("No copies are available", "Checked out", loan.getDueDate().toString());
        assertThat(get("/inventory").body()).contains("Checked out");
        assertRedirect(post("/loans/checkout", selection), "/loans");
        assertThat(get("/loans").body()).contains("This copy is already checked out.");

        assertRedirect(post("/loans/return/" + loan.getId(), ""), "/loans");
        assertThat(get("/loans").body()).contains("Returned", "Check out for 14 days");
        assertThat(get("/inventory").body()).contains("Available");
        assertRedirect(post("/loans/return/" + loan.getId(), ""), "/loans");
        assertThat(get("/loans").body()).contains("This loan has already been returned.");

        assertRedirect(post("/inventory/delete/" + copy, ""), "/inventory");
        assertThat(get("/inventory").body()).contains("A copy with loan history cannot be deleted.");
        assertRedirect(post("/members/delete/" + member, ""), "/members");
        assertThat(get("/members").body()).contains("A member with loan history cannot be deleted.");
        assertRedirect(post("/loans/checkout", selection), "/loans");
        assertThat(loans.findAllByOrderByIdDesc()).hasSize(2);
    }

    private HttpResponse<String> get(String path) throws Exception {
        return browser.send(HttpRequest.newBuilder(uri(path)).GET().build(), HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> post(String path, String form) throws Exception {
        return browser.send(postRequest(path, form), HttpResponse.BodyHandlers.ofString());
    }

    private HttpRequest postRequest(String path, String form) {
        return HttpRequest.newBuilder(uri(path))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(form))
                .build();
    }

    private URI uri(String path) {
        return URI.create("http://localhost:" + port + path);
    }

    private void assertRedirect(HttpResponse<String> response, String path) {
        assertThat(response.statusCode()).isEqualTo(302);
        String location = response.headers().firstValue("Location").orElseThrow();
        String redirectPath = URI.create(location).getPath().split(";", 2)[0];
        assertThat(redirectPath).isEqualTo(path);
    }
}
