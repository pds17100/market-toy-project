package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.repository.CategoryRepository;

//@Component
@RequiredArgsConstructor
public class InitCategory {

    private final CategoryRepository categoryRepository;

//    @PostConstruct
    public void InitCategory() {
        Category top = new Category("상의");
        Category bottom = new Category("하의");
        Category shoes = new Category("신발");

        //대분류 먼저 저장
        categoryRepository.save(top);
        categoryRepository.save(bottom);
        categoryRepository.save(shoes);

        // 자식 카테고리 생성 및 부모 설정
        Category shortSleeve = new Category("반팔");
        shortSleeve.setParent(top);

        Category longSleeve = new Category("긴팔");
        longSleeve.setParent(top);

        Category jeans = new Category("청바지");
        jeans.setParent(bottom);

        Category shortPants = new Category("반바지");
        shortPants.setParent(bottom);

        Category sneakers = new Category("운동화");
        sneakers.setParent(shoes);

        Category sandle = new Category("샌들");
        sandle.setParent(shoes);

        // 저장 (cascade로 자식도 함께 저장됨)
        categoryRepository.save(top);
        categoryRepository.save(bottom);
        categoryRepository.save(shoes);
    }



}
