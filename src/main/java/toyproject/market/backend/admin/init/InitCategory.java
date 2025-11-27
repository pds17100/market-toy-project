package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.repository.*;

@Component
@RequiredArgsConstructor
@Profile("docker")
public class InitCategory {

    private final CategoryRepository categoryRepository;
    private final ItemCategoryRepository itemCategoryRepository;
    private final ItemRepository itemRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderItemRepository orderItemRepository;


    @PostConstruct
    public void InitCategories() {
        if (categoryRepository.count() == 0) {

            Category top = new Category("상의", "M1");
            Category bottom = new Category("하의", "M2");
            Category shoes = new Category("신발", "M3");

            //대분류 먼저 저장
            categoryRepository.save(top);
            categoryRepository.save(bottom);
            categoryRepository.save(shoes);

            // 자식 카테고리 생성 및 부모 설정
            Category shortSleeve = new Category("반팔", "A1");
            shortSleeve.setParent(top);

            Category longSleeve = new Category("긴팔", "A2");
            longSleeve.setParent(top);

            Category jeans = new Category("청바지", "B1");
            jeans.setParent(bottom);

            Category shortPants = new Category("반바지", "B2");
            shortPants.setParent(bottom);

            Category sneakers = new Category("운동화", "C1");
            sneakers.setParent(shoes);

            Category sandle = new Category("샌들", "C2");
            sandle.setParent(shoes);

            // 저장 (cascade로 자식도 함께 저장됨)
            categoryRepository.save(top);
            categoryRepository.save(bottom);
            categoryRepository.save(shoes);

        }
    }



}
