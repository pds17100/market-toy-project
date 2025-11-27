package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Payment;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // imp_uid로 결제 존재 여부 확인 (중복 결제 방지용)
    boolean existsByImpUid(String impUid);

    boolean existsByMerchantUid(String merchantUid);

    // imp_uid로 결제 조회
    Optional<Payment> findByImpUid(String impUid);

    // merchant_uid로 결제 조회
    Optional<Payment> findByMerchantUid(String merchantUid);


    Optional<Payment> findByOrder_Id(Long orderId);

}
