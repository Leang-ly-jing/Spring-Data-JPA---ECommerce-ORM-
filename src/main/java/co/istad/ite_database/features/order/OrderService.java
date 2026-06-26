package co.istad.ite_database.features.order;

import co.istad.ite_database.features.order.dto.CreateOrderRequest;
import co.istad.ite_database.features.order.dto.OrderResponse;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface OrderService {

    OrderResponse createNewOrder(CreateOrderRequest createOrderRequest);
    Page<OrderResponse> findAll(int pageNumber, int pageSize);

    OrderResponse findById(UUID id);

    void softDeleteById(UUID id);
    void hardDeleteById(UUID id);
    void setPaymentById(UUID id);

}
