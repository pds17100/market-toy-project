package toyproject.market.backend.admin.init;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import toyproject.market.backend.domain.Cart;
import toyproject.market.backend.domain.CartItem;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.repository.CartRepository;
import toyproject.market.backend.repository.ItemRepository;
import toyproject.market.backend.repository.MemberRepository;

@Component
@RequiredArgsConstructor
@Profile("docker")
public class InitCart {

    private final CartRepository cartRepository;
    private final MemberRepository memberRepository;
    private final ItemRepository itemRepository;

    //애플리케이션이 완전히 시작 후 실행
    @EventListener(ApplicationReadyEvent.class)
    public void InitCarts() {
        if (cartRepository.count() == 0) {
            Member member = memberRepository.findByEmail("admin@1256")
                    .orElseThrow(() -> new IllegalArgumentException("회원을 찾을수 없습니다."));

            Cart cart = new Cart(member);
            cartRepository.save(cart);

            Item item = itemRepository.findById(1L)
                    .orElseThrow(() -> new IllegalArgumentException("상품을 찾을수 없습니다."));

            CartItem.create(cart, item, 1);
            cartRepository.save(cart);
        }
    }
}
