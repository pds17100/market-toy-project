package toyproject.market.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import toyproject.market.backend.domain.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
