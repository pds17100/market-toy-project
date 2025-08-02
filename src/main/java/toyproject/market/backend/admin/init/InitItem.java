package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import toyproject.market.backend.service.CategoryService;
import toyproject.market.backend.service.ItemService;

@Component
@RequiredArgsConstructor
public class InitItem {

    private final ItemService itemService;
    private final CategoryService categoryService;

    @PostConstruct
    public void InitItem() {
        categoryService.initCategory();
        itemService.initItem();
    }

}
