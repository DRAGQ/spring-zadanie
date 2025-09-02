package sk.streetofcode.productordermanagement.api.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateProductRequest {
    private String name;
    private String description;
    private Long amount;
    private double price;

    public CreateProductRequest(String name, String description, Long amount, double price) {
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.price = price;
    }
}
