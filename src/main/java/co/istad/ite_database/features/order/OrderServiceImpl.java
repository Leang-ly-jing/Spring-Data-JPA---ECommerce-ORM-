package co.istad.ite_database.features.order;

import co.istad.ite_database.features.order.dto.CreateOrderRequest;
import co.istad.ite_database.features.order.dto.OrderResponse;
import co.istad.ite_database.features.product.Product;
import co.istad.ite_database.features.product.ProductRepository;
import co.istad.ite_database.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    @Override
    public Page<OrderResponse> findAll(int pageNumber, int pageSize) {
        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        PageRequest pageRequest = PageRequest.of(pageNumber,pageSize, sortById);
        Page<Order> orders = orderRepository.findAll(pageRequest);
        return orders.map(orderMapper::mapOrderToOrderResponse);
    }


    @Override
    public OrderResponse findById(UUID id) {
            Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Order has been not found"));

            return orderMapper.mapOrderToOrderResponse(order);
    }

    @Override
    public void hardDeleteById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Order has been not found"));
        orderRepository.deleteAllById(id);
        orderRepository.delete(order);
    }

    @Override
    public void setPaymentById(UUID id) {
        Order order = orderRepository.findById(id).
                orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Order has not been pay."));
        order.setStatus(true);
        orderRepository.save(order);
    }

    @Override
    public void softDeleteById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Order has been not found"));
        order.setIsDeleted(true);
        orderRepository.save(order);
    }

    @Override
    public OrderResponse createNewOrder(CreateOrderRequest createOrderRequest) {

        final Order order = orderMapper.mapCreateOrderRequestToOrder(createOrderRequest);

        List<OrderLine> orderLines = new ArrayList<>();
        //validate order list
         boolean isValidOrder = createOrderRequest.orderLines().stream()
                .allMatch(orderLineDto -> {
                    Optional<Product> productOptional = productRepository
                            .findByCode(orderLineDto.code());
                    if(productOptional.isPresent()){
                        OrderLine orderLine = new OrderLine();
                        orderLine.setProduct(productOptional.get());
                        orderLine.setQty(orderLineDto.quantity());
                        orderLine.setUniPrice(orderLineDto.unitPrice());
                        orderLine.setOrder(order);
                        orderLines.add(orderLine);
                        return true;
                    }
                    return false;
                });

         if (!isValidOrder){
             throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                     "Invalid order Line");
         }



        order.setCustomerId(SecurityUtils.extractUserId());

         order.setOrderLines(orderLines);
         order.setOrderedAt(LocalDateTime.now());
         order.setStatus(false);
         order.setIsDeleted(false);



         Order saveOrder = orderRepository.save(order);



        return orderMapper.mapOrderToOrderResponse(saveOrder);
    }
}
