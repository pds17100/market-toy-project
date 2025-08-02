package toyproject.market.backend.dto.main;

import lombok.Builder;
import lombok.Data;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.dto.item.ItemResponseDto;

import java.util.List;

@Data
@Builder
public class MainPageResponseDto {

    private List<CategoryResponseDto> categoryResponseDtos;
    private List<ItemResponseDto> discountedItems;
    private List<ItemResponseDto> latestItems;

}
