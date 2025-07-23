package toyproject.market.backend.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@NoArgsConstructor
@Getter
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private Long id;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "cart_id")
    private Cart cart;


    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "item_id")
    private Item item;

    private int quantity;

    public CartItem(Cart cart, Item item, int quantity) {
        this.cart = cart;
        this.item = item;
        this.quantity = quantity;
    }

    public void increaseQuantity(int quantity) {
        this.quantity += quantity;
    }

    //정적 팩토리 메소드
    public static CartItem create(Cart cart, Item item, int quantity) {
        CartItem cartItem = new CartItem(cart, item, quantity);
        cart.getCartItems().add(cartItem);  //양방향 연관관계 설정
        return cartItem;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

/*    public void updateQuantity(int quantity) {
        this.quantity = quantity;
    }*/

}
