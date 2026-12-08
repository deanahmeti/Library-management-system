package Library.Management.System.service;

import Library.Management.System.model.BookCopy;
import Library.Management.System.repository.BookCopyRepository;
import Library.Management.System.repository.BookRepository;
import Library.Management.System.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class InventoryService {
    private final BookCopyRepository copies;
    private final BookRepository books;
    private final LoanRepository loans;

    public InventoryService(BookCopyRepository copies, BookRepository books, LoanRepository loans) {
        this.copies = copies;
        this.books = books;
        this.loans = loans;
    }

    public List<BookCopy> listCopies() {
        return copies.findAllByOrderByIdAsc();
    }

    public List<BookCopy> availableCopies() {
        return copies.findAvailable();
    }

    public Set<Long> checkedOutCopyIds() {
        return loans.findCheckedOutCopyIds();
    }

    @Transactional
    public void addCopy(Long bookId) {
        var book = books.findLockedById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found."));
        copies.save(new BookCopy(book));
    }

    @Transactional
    public void deleteCopy(Long id) {
        var copy = copies.findLockedById(id)
                .orElseThrow(() -> new IllegalArgumentException("Copy not found."));
        if (loans.existsByCopyId(id)) {
            throw new IllegalArgumentException("A copy with loan history cannot be deleted.");
        }
        copies.delete(copy);
    }
}
