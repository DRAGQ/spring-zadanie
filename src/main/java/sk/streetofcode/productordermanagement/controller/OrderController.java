package sk.streetofcode.productordermanagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sk.streetofcode.productordermanagement.api.request.CreateOrderProductRequest;
import sk.streetofcode.productordermanagement.api.response.OrderResponse;
import sk.streetofcode.productordermanagement.service.OrderService;

@RestController
@RequestMapping("order")
public class OrderController {
    private final OrderService orderService;
    OrderService service;

    public OrderController(OrderService service, OrderService orderService) {
        this.service = service;
        this.orderService = orderService;
    }

    @GetMapping("{id}")
    public ResponseEntity<OrderResponse> getOrder(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(service.findOrderById(id));
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder() {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create());
    }

    @PostMapping("{id}/pay")
    public ResponseEntity<String> payOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.payForOrder(id));
    }

    @PostMapping("{id}/add")
    public ResponseEntity<OrderResponse> addProductIntoOrder(
            @PathVariable Long id,
            @RequestBody CreateOrderProductRequest request
    ) {
        return ResponseEntity.ok(orderService.addProductToOrder(id, request.getProductId(), request.getAmount()));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
