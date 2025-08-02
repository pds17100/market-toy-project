package toyproject.market.backend.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;
import toyproject.market.backend.domain.Category;

@Data
@AllArgsConstructor
public class CategoryRequestDto {
    private String name;
    private Long parentId;

    public Category toEntity() {
        return new Category(this.name);
    }

}
