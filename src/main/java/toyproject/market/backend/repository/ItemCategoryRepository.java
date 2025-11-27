package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.domain.ItemCategory;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemCategoryRepository extends JpaRepository<ItemCategory, Long> {
    List<ItemCategory> findByCategory_Id(Long categoryId);

    List<ItemCategory> findByItemId(Long itemId);

    Optional<ItemCategory> findByItemIdAndCategoryId(Long itemId, Long categoryId);

    void deleteByItemId(Long itemId);

    List<ItemCategory> findByCategory(Category category);

}
