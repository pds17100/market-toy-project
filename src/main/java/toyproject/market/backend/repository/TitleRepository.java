package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Title;

@Repository
public interface TitleRepository extends JpaRepository<Title, Long> {

}
