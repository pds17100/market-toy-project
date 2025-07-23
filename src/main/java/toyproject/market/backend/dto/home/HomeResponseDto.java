package toyproject.market.backend.dto.home;

import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.dto.item.ItemResponseDto;

import java.util.List;

@Data
@NoArgsConstructor
public class HomeResponseDto {
    private List<CategoryResponseDto> categories;
    private List<ItemResponseDto> items;

    public HomeResponseDto(List<CategoryResponseDto> categories, List<ItemResponseDto> items) {
        this.categories = categories;
        this.items = items;
    }

}
