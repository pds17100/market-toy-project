package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    @EntityGraph(attributePaths = "cart")
    Optional<Member> findByEmail(String email);

    @EntityGraph(attributePaths = "cart")
    List<Member> findAll();

}
