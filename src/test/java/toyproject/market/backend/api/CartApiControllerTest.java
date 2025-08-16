package toyproject.market.backend.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Cart;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;
import toyproject.market.backend.dto.cart.AddCartItemRequestDto;
import toyproject.market.backend.repository.CartRepository;
import toyproject.market.backend.repository.ItemRepository;
import toyproject.market.backend.repository.MemberRepository;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CartApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Member member;
    private Item item;
    private String sessionId;

    @BeforeEach
    void setUp() {
        // 1. 테스트 회원 저장
        member = new Member("홍길동", "서울", "test@naver.com", "password", "010-1111-2222", Role.USER);
        memberRepository.save(member);

        // 2. 장바구니도 미리 만들어 저장 (1:1 연관)
        Cart cart = new Cart(member);
        cartRepository.save(cart);

        // 3. 테스트 상품 저장
        item = new Item("테스트상품", 10000, 20, "테스트 설명");
        itemRepository.save(item);

        // 4. 세션 정보 Redis에 저장
        sessionId = UUID.randomUUID().toString();
        redisTemplate.opsForValue().set(sessionId, member.getEmail(), 7, TimeUnit.DAYS);
        redisTemplate.opsForValue().set(member.getEmail(), sessionId, 7, TimeUnit.DAYS);
    }

//    @Test
    void 장바구니_상품추가_정상작동() throws Exception {
        // 요청 DTO
        AddCartItemRequestDto dto = new AddCartItemRequestDto(item.getId(), 3);

        mockMvc.perform(post("/api/cart")
                        .cookie(new Cookie("sessionId", sessionId))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }

}

