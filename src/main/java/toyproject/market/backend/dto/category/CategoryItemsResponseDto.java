package toyproject.market.backend.dto.category;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.dto.item.ItemResponseDto;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryItemsResponseDto {

    private CategoryResponseDto category;
    private List<ItemResponseDto> items;

}
