package toyproject.market.backend.dto.category;

import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.domain.Category;

@Data
@NoArgsConstructor
public class CategoryResponseDto {
    private String name;
    private Long parentId;

    public CategoryResponseDto(Category category) {
        this.name = category.getName();
        this.parentId = category.getParent() != null ? category.getParent().getId() : null;
    }

}
