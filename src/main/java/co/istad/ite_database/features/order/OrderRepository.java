package co.istad.ite_database.features.order;

import co.istad.ite_database.features.order.dto.OrderResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    void deleteAllById(UUID id);

}
