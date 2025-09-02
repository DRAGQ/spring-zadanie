package sk.streetofcode.productordermanagement.api.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderResponse {
    private Long id;
    private List<OrderProductResponse> shoppingList;
    private boolean paid;
}
