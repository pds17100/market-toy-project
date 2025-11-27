package toyproject.market.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.service.ItemService;

@Controller
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;


    /**
     *  상품 상세
     */
    @GetMapping("/items/{id}")
    public String showItem(@RequestParam Long itemId, Model model) {
        Item findItem = itemService.findOne(itemId);
        model.addAttribute("item", findItem);
        return "items/itemDetail";
    }
}
