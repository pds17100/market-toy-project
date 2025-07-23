package toyproject.market.backend.admin;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.service.ItemService;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminLoginController {

    private final ItemService itemService;

    @GetMapping("/login") //admin 로그인 페이지
    public String adminLogin() {

        return "/admin/login";
    }

    @PostMapping("/login")
    public String adminHome() { //admin 에 로그인 했을때

/*        if (null) {
            return "/admin/login";
        }*/

        return "/admin";
    }


}
