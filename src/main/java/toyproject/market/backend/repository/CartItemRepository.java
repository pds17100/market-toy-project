package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Cart;
import toyproject.market.backend.domain.CartItem;
import toyproject.market.backend.domain.Item;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    @EntityGraph(attributePaths = {"cart.member", "item.discount"})
    Optional<CartItem> findByCartAndItem(Cart cart, Item item);
}
