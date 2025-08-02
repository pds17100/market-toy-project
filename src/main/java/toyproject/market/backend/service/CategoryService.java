package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.dto.category.CategoryRequestDto;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional
    public Long createCategory(CategoryRequestDto requestDto) {
        Category category = new Category(requestDto.getName());

        if (requestDto.getParentId() != null) {
            Category parent = categoryRepository.findById(requestDto.getParentId())
                    .orElseThrow(() -> new IllegalArgumentException("부모 카테고리를 찾을 수 없습니다."));
            category.setParent(parent);
        }

        return categoryRepository.save(category).getId();
    }

    /**
     *  카테고리 조회
     */
    public List<CategoryResponseDto> findCategoryDtos() {
        return categoryRepository.findAll().stream()
                .map(CategoryResponseDto::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public void initCategory() {
        CategoryRequestDto category1 = new CategoryRequestDto("상의", null);
        CategoryRequestDto category2 = new CategoryRequestDto("하의", null);
        CategoryRequestDto category3 = new CategoryRequestDto("신발", null);
        categoryRepository.save(category1.toEntity());
        categoryRepository.save(category2.toEntity());
        categoryRepository.save(category3.toEntity());
    }


}
