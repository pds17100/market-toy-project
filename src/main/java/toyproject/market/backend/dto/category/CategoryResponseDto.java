package toyproject.market.backend.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.domain.Category;

@Data
@NoArgsConstructor
public class CategoryResponseDto {
    private Long categoryId;
    private String name;
    private String code;
    private Long parentId;

    public CategoryResponseDto(Category category) {
        this.categoryId = category.getId();
        this.name = category.getName();
        this.code = category.getCode();
        this.parentId = category.getParent() != null ? category.getParent().getId() : null;
    }

}
