package Library.Management.System.service;

import Library.Management.System.model.Loan;
import Library.Management.System.repository.BookCopyRepository;
import Library.Management.System.repository.LoanRepository;
import Library.Management.System.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {
    private static final int LOAN_DAYS = 14;

    private final LoanRepository loans;
    private final BookCopyRepository copies;
    private final MemberRepository members;

    public LoanService(LoanRepository loans, BookCopyRepository copies, MemberRepository members) {
        this.loans = loans;
        this.copies = copies;
        this.members = members;
    }

    public List<Loan> listLoans() {
        return loans.findAllByOrderByIdDesc();
    }

    @Transactional
    public Loan checkout(Long copyId, Long memberId) {
        // Serialize changes to a copy so two requests cannot check it out at once.
        var copy = copies.findLockedById(copyId)
                .orElseThrow(() -> new IllegalArgumentException("Copy not found."));
        if (loans.existsByCopyIdAndReturnedDateIsNull(copyId)) {
            throw new IllegalArgumentException("This copy is already checked out.");
        }
        var member = members.findLockedById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found."));
        LocalDate today = LocalDate.now();
        return loans.save(new Loan(copy, member, today, today.plusDays(LOAN_DAYS)));
    }

    @Transactional
    public void returnLoan(Long id) {
        var loan = loans.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found."));
        // A version check prevents simultaneous returns from overwriting one another.
        if (loan.getReturnedDate() != null) {
            throw new IllegalArgumentException("This loan has already been returned.");
        }
        loan.markReturned(LocalDate.now());
    }
}
