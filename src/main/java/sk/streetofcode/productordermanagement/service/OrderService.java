package sk.streetofcode.productordermanagement.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import sk.streetofcode.productordermanagement.api.exception.BadRequestException;
import sk.streetofcode.productordermanagement.api.exception.NotFoundException;
import sk.streetofcode.productordermanagement.api.mapper.DtoMapper;
import sk.streetofcode.productordermanagement.api.response.OrderResponse;
import sk.streetofcode.productordermanagement.entity.Order;
import sk.streetofcode.productordermanagement.repository.OrderJpaRepository;

import java.util.Collections;

@Service
public class OrderService {
    private final OrderJpaRepository repository;

    public OrderService(OrderJpaRepository repository) {
        this.repository = repository;
    }

    public OrderResponse findOrderById(Long id) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order with id: " + id + " was not found"));

        return DtoMapper.toOrderResponse(order);
    }

    public OrderResponse create() {
        final Order order = new Order();
        order.setProducts(Collections.emptyList());
        order.setPaid(false);

        return DtoMapper.toOrderResponse(repository.save(order));
    }

    @Transactional
    public OrderResponse addProductToOrder(Long orderId, Long productId, Long amount) {
        Long amountOfProduct = repository.findAmountProductById(productId)
                .orElseThrow(() -> new NotFoundException("Product with id: " + productId + " was not found"));
        Order order = repository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order with id: " + orderId + " was not found"));

        boolean isPaid = repository.checkIfIsPaid(orderId);
        if (isPaid) {
            throw new BadRequestException("Order with id: " + orderId + " is already paid");
        } else if (amountOfProduct < amount) {
            throw new BadRequestException("Not enough product with id " + productId);
        } else {
            Integer updatedRows = repository.updateAmountInOrder(amount, orderId, productId);
            if (updatedRows == 0) {
                repository.insertProductToOrder(orderId, productId, amount);
            }
            repository.decreaseAmountOfProduct(productId, amount);
            return DtoMapper.toOrderResponse(order);
        }
    }

    public String payForOrder(Long id) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order with id: " + id + " was not found"));
        if (order.isPaid()) {
            throw new BadRequestException("Order with id: " + id + " is already paid");
        } else {
            order.setPaid(true);
            double totalPrice = repository.findSumOfOrder(id);
            repository.save(order);
            return (Double.toString(totalPrice).replaceAll("\\.", ","));
        }
    }

    public void delete(Long id) {
        if (repository.existsById(id.intValue())) {
            repository.deleteById(id.intValue());
        } else {
            throw new NotFoundException("Order with id: " + id + " was not found");
        }
    }
}
