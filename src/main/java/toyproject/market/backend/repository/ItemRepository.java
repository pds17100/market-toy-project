package toyproject.market.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Item;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
/*    @Query("""
            SELECT DISTINCT i FROM Item i
            LEFT JOIN FETCH i.discount d
            LEFT JOIN FETCH i.itemCategories ic
            LEFT JOIN FETCH ic.category
            """)
    List<Item> findAllWithCategoryAndDiscount();*/


    //할인 하는 상품 조회
    @Query("""
            SELECT i FROM Item i JOIN i.discount d 
            WHERE :now BETWEEN d.startDate AND d.endDate
            """)
    Page<Item> findDiscountedItems(@Param("now") LocalDateTime now, Pageable pageable);

}
