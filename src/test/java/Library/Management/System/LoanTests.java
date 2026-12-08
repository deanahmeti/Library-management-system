package Library.Management.System;

import Library.Management.System.model.Book;
import Library.Management.System.model.BookCopy;
import Library.Management.System.model.Loan;
import Library.Management.System.model.Member;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class LoanTests {
    @Test
    void onlyOpenLoansPastTheirDueDateAreOverdue() {
        LocalDate today = LocalDate.now();
        var copy = new BookCopy(new Book());
        var member = new Member();
        var dueToday = new Loan(copy, member, today.minusDays(14), today);
        var dueYesterday = new Loan(copy, member, today.minusDays(15), today.minusDays(1));

        assertThat(dueToday.isOverdue()).isFalse();
        assertThat(dueYesterday.isOverdue()).isTrue();
        dueYesterday.markReturned(today);
        assertThat(dueYesterday.isOverdue()).isFalse();
    }
}
