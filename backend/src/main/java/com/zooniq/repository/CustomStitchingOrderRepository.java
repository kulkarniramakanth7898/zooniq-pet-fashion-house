package com.zooniq.repository;

import com.zooniq.domain.CustomStitchingOrder;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CustomStitchingOrderRepository extends JpaRepository<CustomStitchingOrder, Long> {
    @EntityGraph(attributePaths = {"clothStyle"})
    List<CustomStitchingOrder> findAllByOrderByCreatedAtDesc();

    @EntityGraph(attributePaths = {"clothStyle"})
    Optional<CustomStitchingOrder> findByTicketNumberIgnoreCaseAndCustomerPhone(String ticketNumber, String customerPhone);

    @EntityGraph(attributePaths = {"clothStyle"})
    Optional<CustomStitchingOrder> findWithStyleById(Long id);
}
