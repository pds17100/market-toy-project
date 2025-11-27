package toyproject.market.backend.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryRequestDto {
    private String name;
    private Long parentId;
    private String code;
}
