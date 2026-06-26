package co.istad.ite_database.features.order;

import co.istad.ite_database.features.order.dto.CreateOrderRequest;
import co.istad.ite_database.features.order.dto.OrderResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

   Order mapCreateOrderRequestToOrder(CreateOrderRequest createOrderRequest);
   OrderResponse mapOrderToOrderResponse(Order order);


}
