package sk.streetofcode.productordermanagement.api.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddedAmountOfProductRequest {
    private Long amount;

    public AddedAmountOfProductRequest(){};

    public AddedAmountOfProductRequest(Long amount) {
        this.amount = amount;
    }
}
