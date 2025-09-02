package sk.streetofcode.productordermanagement.api.mapper;


import sk.streetofcode.productordermanagement.api.response.OrderProductResponse;
import sk.streetofcode.productordermanagement.api.response.OrderResponse;
import sk.streetofcode.productordermanagement.api.response.ProductAmountResponse;
import sk.streetofcode.productordermanagement.api.response.ProductResponse;
import sk.streetofcode.productordermanagement.entity.Order;
import sk.streetofcode.productordermanagement.entity.Product;

import java.util.List;

public class DtoMapper {
    public static ProductResponse toProductResponse(Product product) {
        final ProductResponse productResponse = new ProductResponse();
        productResponse.setId(product.getId());
        productResponse.setName(product.getName());
        productResponse.setDescription(product.getDescription());
        productResponse.setAmount(product.getAmount());
        productResponse.setPrice(product.getPrice());
        return productResponse;
    }

    public static ProductAmountResponse toProductAmountResponse(Product product) {
        final ProductAmountResponse productAmountResponse = new ProductAmountResponse();
        productAmountResponse.setAmount(product.getAmount());
        return productAmountResponse;
    }

    public static OrderResponse toOrderResponse(Order order) {
        final OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(order.getId());
            final List<OrderProductResponse> products = order.getProducts()
                    .stream()
                    .map(product -> {
                        final OrderProductResponse opResponse = new OrderProductResponse();
                        opResponse.setProductId(product.getProduct().getId());
                        opResponse.setAmount(product.getAmount());
                        return opResponse;
                    }).toList();
            orderResponse.setShoppingList(products);
        orderResponse.setPaid(order.isPaid());
        return orderResponse;
    }
}
