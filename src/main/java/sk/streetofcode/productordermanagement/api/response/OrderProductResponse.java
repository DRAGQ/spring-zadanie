package sk.streetofcode.productordermanagement.api.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderProductResponse {
    private Long productId;
    private Long amount;
}
