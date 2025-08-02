package toyproject.market.backend.admin.restcontroller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.admin.dto.discount.DiscountRequestDto;
import toyproject.market.backend.admin.dto.discount.DiscountResponseDto;
import toyproject.market.backend.service.DiscountService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/discounts")
public class AdminDiscountController {

    private final DiscountService discountService;

    /**
     * 할인 등록
     */
    @Operation(summary = "admin에서 할인 등록", description = "admin에서 할인 등록 입니다.")
    @PostMapping
    public ResponseEntity<DiscountResponseDto> registerDiscount(@RequestBody DiscountRequestDto discountRequestDto) {
        DiscountResponseDto response = discountService.registerDiscount(discountRequestDto);
        return ResponseEntity.ok(response);
    }

    /**
     *  할인 수정
     */
    @PutMapping("/{id}")
    public ResponseEntity<DiscountResponseDto> updateDiscount(@PathVariable("id") Long id, @RequestBody DiscountRequestDto discountRequestDto) {
        DiscountResponseDto response = discountService.updateDiscount(id, discountRequestDto);
        return ResponseEntity.ok(response);
    }

    /**
     * 할인 삭제
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiscount(@PathVariable Long id) {
        discountService.deleteDiscount(id);
        return ResponseEntity.noContent().build();
    }

    /**
     *  현재 적용중인 할인들을 조회
     */
    @GetMapping("/active")
    public ResponseEntity<List<DiscountResponseDto>> getDiscountedItems() {
        List<DiscountResponseDto> discountedItems = discountService.getDiscountedItems();
        return ResponseEntity.ok(discountedItems);
    }

}
