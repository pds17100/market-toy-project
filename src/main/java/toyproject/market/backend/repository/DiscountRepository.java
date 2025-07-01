package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Discount;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiscountRepository extends JpaRepository<Discount, Long> {
    Optional<Discount> findByItemId(Long itemId);

    @Query("SELECT d FROM Discount d JOIN FETCH d.item")
    List<Discount> findAllWithItem();


}
