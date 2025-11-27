package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.dto.category.CategoryRequestDto;
import toyproject.market.backend.repository.ItemRepository;
import toyproject.market.backend.service.CategoryService;
import toyproject.market.backend.service.ItemService;

@Component
@RequiredArgsConstructor
@Profile("docker")
public class InitItem {

    private final ItemService itemService;
    private final ItemRepository itemRepository;

    @PostConstruct
    public void InitItems() {
        if (itemRepository.count() == 0) {
            itemService.initItem();
        }
    }

}
