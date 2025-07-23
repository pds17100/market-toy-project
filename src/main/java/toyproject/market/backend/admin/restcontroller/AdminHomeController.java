package toyproject.market.backend.admin.restcontroller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.dto.home.HomeResponseDto;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.service.CategoryService;
import toyproject.market.backend.service.ItemService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/home")
public class AdminHomeController {

    private final CategoryService categoryService;
    private final ItemService itemService;

    @GetMapping("/")
    public ResponseEntity<HomeResponseDto> home() {
        List<CategoryResponseDto> categories = categoryService.findCategoryDtos();
        List<ItemResponseDto> items = itemService.findAllItemDtos();
        HomeResponseDto response = new HomeResponseDto(categories, items);
        return ResponseEntity.ok(response);
    }


}
