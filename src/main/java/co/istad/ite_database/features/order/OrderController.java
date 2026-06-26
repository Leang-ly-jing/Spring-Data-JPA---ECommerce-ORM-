package co.istad.ite_database.features.order;

import co.istad.ite_database.features.category.dto.CategoryResponse;
import co.istad.ite_database.features.order.dto.CreateOrderRequest;
import co.istad.ite_database.features.order.dto.OrderResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public OrderResponse createNewOrder(@Valid @RequestBody
                                            CreateOrderRequest createOrderRequest){
        return orderService.createNewOrder(createOrderRequest);
    }

    @GetMapping("/{id}")
    public OrderResponse findById(
            @PathVariable UUID id) {
        return orderService.findById(id);
    }

    @GetMapping
    public Page<OrderResponse> findAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "25") int pageSize) {
        return orderService.findAll(pageNumber, pageSize);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void hardDeleteById(
            @PathVariable UUID id) {
        orderService.hardDeleteById(id);
    }

    @PutMapping("/{id}/soft-delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void softDeleteById(
            @PathVariable UUID id) {
        orderService.softDeleteById(id);
    }

    @PutMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void  setPaymentById(
            @PathVariable UUID id
    ){
        orderService.setPaymentById(id);
    }



}
