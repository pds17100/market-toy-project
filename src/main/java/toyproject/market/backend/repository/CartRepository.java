package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Cart;
import toyproject.market.backend.domain.Member;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByMember(Member member);

    @Query("""
            select c from Cart c 
            join fetch c.cartItems ci 
            join fetch ci.item i 
            left join fetch i.discount 
            where c.member = :member
            """)
    Optional<Cart> findWithItemsAndDiscountsByMember(@Param("member") Member member);

}
