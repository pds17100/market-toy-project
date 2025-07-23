package toyproject.market.backend.dto.category;

import lombok.Data;

@Data
public class CategoryRequestDto {
    private String name;
    private Long parentId;
}
