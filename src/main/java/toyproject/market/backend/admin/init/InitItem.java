package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.dto.category.CategoryRequestDto;
import toyproject.market.backend.service.CategoryService;
import toyproject.market.backend.service.ItemService;

//@Component
@RequiredArgsConstructor
public class InitItem {

    private final ItemService itemService;

//    @PostConstruct
    public void InitItem() {
        itemService.initItem();
    }

}
