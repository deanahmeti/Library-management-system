package Library.Management.System.repository;

import Library.Management.System.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Set;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    boolean existsByCopyIdAndReturnedDateIsNull(Long copyId);
    boolean existsByCopyId(Long copyId);
    boolean existsByMemberId(Long memberId);
    List<Loan> findAllByOrderByIdDesc();

    @Query("select loan.copy.id from Loan loan where loan.returnedDate is null")
    Set<Long> findCheckedOutCopyIds();
}
