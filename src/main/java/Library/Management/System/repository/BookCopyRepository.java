package Library.Management.System.repository;

import Library.Management.System.model.BookCopy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
import java.util.List;

public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {

    boolean existsByBookId(Long bookId);
    List<BookCopy> findAllByOrderByIdAsc();

    @Query("select copy from BookCopy copy where not exists " +
           "(select loan.id from Loan loan where loan.copy = copy and loan.returnedDate is null) " +
           "order by copy.id")
    List<BookCopy> findAvailable();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select item from BookCopy item where item.id = :id")
    Optional<BookCopy> findLockedById(@Param("id") Long id);
}
