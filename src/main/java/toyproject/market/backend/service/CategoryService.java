package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.dto.category.CategoryRequestDto;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.dto.category.CategoryWithItemsDto;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.repository.CategoryRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;

    /**
     *  카테고리 생성
     */
    @Transactional
    public CategoryResponseDto createCategory(CategoryRequestDto requestDto) {
        Category category = new Category(requestDto.getName(), requestDto.getCode());

        if (requestDto.getParentId() != null) {
            Category parent = categoryRepository.findById(requestDto.getParentId())
                    .orElseThrow(() -> new IllegalArgumentException("부모 카테고리를 찾을 수 없습니다."));
            category.setParent(parent);
        }

        return new CategoryResponseDto(categoryRepository.save(category));
    }

    /**
     *  모든 카테고리 조회
     */
    public List<CategoryWithItemsDto> getAllCategories() {
        // 1. 대분류 + 소분류 조회
        List<Category> rootCategories = categoryRepository.findRootCategoriesWithChildren();

        // 2. 모든 카테고리 수집
        List<Category> allCategories = new ArrayList<>(rootCategories);
        rootCategories.forEach(root -> allCategories.addAll(root.getChild()));

        // 3. 상품 정보 한 번에 조회
        if (!allCategories.isEmpty()) {
            categoryRepository.fetchItemCategories(allCategories);
        }

        return rootCategories.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     *  특정 카테고리 조회
     */
    public CategoryWithItemsDto getCategoryWithItemsByCode(String code) {
        // 1. 카테고리 + 소분류 조회
        Category category = categoryRepository.findByCodeWithChildren(code)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 카테고리 코드입니다: " + code));

        // 2. 모든 카테고리 수집
        List<Category> allCategories = new ArrayList<>();
        allCategories.add(category);
        allCategories.addAll(category.getChild());

        // 3. 상품 정보 조회
        if (!allCategories.isEmpty()) {
            categoryRepository.fetchItemCategories(allCategories);
        }

        return convertToDto(category);
    }

    // 재귀적으로 DTO 변환
    private CategoryWithItemsDto convertToDto(Category category) {
        CategoryWithItemsDto dto = new CategoryWithItemsDto(category);

        dto.setSubCategories(
                category.getChild().stream()
                        .map(this::convertToDto)
                        .collect(Collectors.toList())
        );

        dto.setItems(
                category.getItemCategories().stream()
                        .map(ic -> new ItemResponseDto(ic.getItem()))
                        .collect(Collectors.toList())
        );

        return dto;
    }



    /**
     *  카테고리들만 조회
     */
    public List<CategoryResponseDto> findCategoryDtos() {
        return categoryRepository.findAll().stream()
                .map(CategoryResponseDto::new)
                .collect(Collectors.toList());
    }


}
