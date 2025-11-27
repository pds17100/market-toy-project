package toyproject.market.backend.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.dto.item.ItemResponseDto;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryWithItemsDto {

    private Long categoryId;
    private String name;
    private String code;
    private Long parentId;
    private List<CategoryWithItemsDto> subCategories;
    private List<ItemResponseDto> items;

    public CategoryWithItemsDto(Category category) {
        this.categoryId = category.getId();
        this.name = category.getName();
        this.code = category.getCode();
        this.parentId = category.getParent() != null ? category.getParent().getId() : null;
        this.subCategories = new ArrayList<>();
        this.items = new ArrayList<>();

    }

}
