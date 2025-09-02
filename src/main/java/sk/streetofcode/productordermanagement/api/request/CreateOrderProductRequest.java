package sk.streetofcode.productordermanagement.api.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderProductRequest {
    private Long productId;
    private Long amount;

    public CreateOrderProductRequest(Long productId, Long amount) {
        this.productId = productId;
        this.amount = amount;
    }
}


