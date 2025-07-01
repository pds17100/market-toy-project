package toyproject.market.backend.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.admin.dto.discount.DiscountRequestDto;
import toyproject.market.backend.admin.dto.discount.DiscountResponseDto;
import toyproject.market.backend.domain.Discount;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.repository.DiscountRepository;
import toyproject.market.backend.repository.ItemRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DiscountService {

    private final DiscountRepository discountRepository;
    private final ItemRepository itemRepository;

    /**
     *  할인 등록
     */
    @Transactional
    public DiscountResponseDto registerDiscount(@Valid DiscountRequestDto discountRequestDto) {
        Item item = itemRepository.findById(discountRequestDto.getItemId())
                .orElseThrow(() -> new IllegalArgumentException("상품이 존재하지 않습니다."));

        Optional<Discount> existing = discountRepository.findByItemId(item.getId());

        Discount discount;

        if (existing.isPresent()) {
            discount = existing.get();
            discount.update(discountRequestDto.getDiscountRate(), discountRequestDto.getStartDate(), discountRequestDto.getEndDate());
        } else {
            discount = Discount.create(item, discountRequestDto.getDiscountRate(), discountRequestDto.getStartDate(), discountRequestDto.getEndDate());
            discountRepository.save(discount);
        }
        return new DiscountResponseDto(discount);
    }

    /**
     *  할인 수정
     */
    @Transactional
    public DiscountResponseDto updateDiscount(Long discountId, DiscountRequestDto discountRequestDto) {
        Discount discount = discountRepository.findById(discountId)
                .orElseThrow(() -> new IllegalArgumentException("해당 할인 내역이 존재하지 않습니다."));

        discount.update(discountRequestDto.getDiscountRate(), discountRequestDto.getStartDate(), discountRequestDto.getEndDate());
        return new DiscountResponseDto(discount);
    }

    /**
     * 할인 삭제
     */
    @Transactional
    public void deleteDiscount(Long discountId) {
        Discount discount = discountRepository.findById(discountId)
                .orElseThrow(() -> new IllegalArgumentException("해당 할인 내역이 존재하지 않습니다."));

        discountRepository.delete(discount);
    }

    /**
     * 할인 적용된 상품 리스트
     */

/*    public List<DiscountResponseDto> getDiscountedItems() {
        return discountRepository.findAll().stream()
                .filter(Discount::isActive)
                .map(DiscountResponseDto::new)
                .collect(Collectors.toList());
    }*/


    /**
     * 할인 적용된 상품 리스트 성능 최적화 ver
     */
    public List<DiscountResponseDto> getDiscountedItems() {
        return discountRepository.findAllWithItem().stream()
                .filter(Discount::isActive)
                .map(DiscountResponseDto::new)
                .collect(Collectors.toList());
    }


}
