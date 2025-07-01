package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Item;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    @Query("SELECT i FROM Item i " +
           "JOIN FETCH i.category " +
           "JOIN FETCH i.discount")
    List<Item> findAllWithCategoryAndDiscount();
}
