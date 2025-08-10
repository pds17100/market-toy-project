package toyproject.market.backend.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Getter
@Table(name = "discount")
public class Discount {
    @Id
    @GeneratedValue
    @Column(name = "discount_id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false, unique = true)
    private Item item;

    private Integer discountRate;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime startDate;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime endDate;

    protected Discount() {}

    /**
     *  생성 메서드
     */
    public static Discount create(Item item, Integer discountRate, LocalDateTime start, LocalDateTime end) {
        Discount discount = new Discount();
        discount.item = item;
        discount.discountRate = discountRate;
        discount.startDate = start;
        discount.endDate = end;

        discount.setItem(item);
        item.setDiscount(discount);
        return discount;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    /**
     *  수정 메서드
     */
    public void update(Integer rate, LocalDateTime start, LocalDateTime end) {
        this.discountRate = rate;
        this.startDate = start;
        this.endDate = end;
    }


    /**
     *  할인인지 아닌지
     * */
    public boolean isActive() {
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(startDate) && now.isBefore(endDate);
    }

    /**
     *  할인된 가격 계산
     */
/*    public int getDiscountedPrice() {
        if (!isActive()) {
            return item.getPrice();
        }
        return item.getPrice() - (item.getPrice() * discountRate / 100);
    }*/

    public int getDiscountedPrice(int originalPrice) {
        if (!isActive()) {
            return originalPrice;
        }
        return originalPrice - (originalPrice * discountRate / 100);
    }

}
