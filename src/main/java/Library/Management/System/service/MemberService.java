package Library.Management.System.service;

import Library.Management.System.model.Member;
import Library.Management.System.repository.LoanRepository;
import Library.Management.System.repository.MemberRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository members;
    private final LoanRepository loans;

    public MemberService(MemberRepository members, LoanRepository loans) {
        this.members = members;
        this.loans = loans;
    }

    public List<Member> listMembers() {
        return members.findAllByOrderByNameAsc();
    }

    public Optional<Member> findMember(Long id) {
        return members.findById(id);
    }

    @Transactional
    public void saveMember(Long id, Member form) {
        Member member = id == null ? new Member() : lockMember(id);
        String email = form.getEmail().trim().toLowerCase(Locale.ROOT);
        boolean duplicate = id == null ? members.existsByEmail(email)
                : members.existsByEmailAndIdNot(email, id);
        if (duplicate) {
            throw new IllegalArgumentException("A member with this email already exists.");
        }
        member.setName(form.getName().trim());
        member.setEmail(email);
        try {
            members.saveAndFlush(member);
        } catch (DataIntegrityViolationException ex) {
            throw new IllegalArgumentException("A member with this email already exists.", ex);
        }
    }

    @Transactional
    public void deleteMember(Long id) {
        Member member = lockMember(id);
        if (loans.existsByMemberId(id)) {
            throw new IllegalArgumentException("A member with loan history cannot be deleted.");
        }
        members.delete(member);
    }

    private Member lockMember(Long id) {
        return members.findLockedById(id)
                .orElseThrow(() -> new IllegalArgumentException("Member not found."));
    }
}
