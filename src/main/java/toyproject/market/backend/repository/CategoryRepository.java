package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Category;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);

    /**
     * 현재 카테고리 + 직계 자식 카테고리 ID 조회
     */
    @Query("SELECT c.id FROM Category c WHERE c.id = :categoryId OR c.parent.id = :categoryId")
    List<Long> findCategoryIdsIncludingChildren(@Param("categoryId") Long categoryId);


    // 대분류 + 소분류만 조회
    @Query("SELECT DISTINCT c FROM Category c " +
            "LEFT JOIN FETCH c.child " +
            "WHERE c.parent IS NULL")
    List<Category> findRootCategoriesWithChildren();

    // 특정 카테고리 + 소분류만 조회
    @Query("SELECT DISTINCT c FROM Category c " +
            "LEFT JOIN FETCH c.child " +
            "WHERE c.code = :code")
    Optional<Category> findByCodeWithChildren(@Param("code") String code);

    // 카테고리들의 상품 정보 조회
    @Query("SELECT DISTINCT c FROM Category c " +
            "LEFT JOIN FETCH c.itemCategories ic " +
            "LEFT JOIN FETCH ic.item " +
            "WHERE c IN :categories")
    List<Category> fetchItemCategories(@Param("categories") List<Category> categories);

    @Query("SELECT c FROM Category c " +
            "LEFT JOIN FETCH c.parent " +
            "WHERE c.id = :id")
    Optional<Category> findByIdWithParent(@Param("id") Long id);


//    Optional<Category> findByCode(String code);

//    List<Category> findByParent(Category parent);

}
