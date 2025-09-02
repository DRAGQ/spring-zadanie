package sk.streetofcode.productordermanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sk.streetofcode.productordermanagement.api.request.CreateProductRequest;
import sk.streetofcode.productordermanagement.api.request.AddedAmountOfProductRequest;
import sk.streetofcode.productordermanagement.api.response.ProductAmountResponse;
import sk.streetofcode.productordermanagement.api.response.ProductResponse;
import sk.streetofcode.productordermanagement.entity.Product;
import sk.streetofcode.productordermanagement.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {
    ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts(
            @RequestParam(required = false, defaultValue = "") String searchText
    ) {
        return ResponseEntity.ok(service.findAll(searchText));
    }

    @GetMapping("{id}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("{id}/amount")
    public ResponseEntity<ProductAmountResponse> getAmountOfProduct(@PathVariable Long id) {
        return ResponseEntity.ok(service.findAmountById(id));
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody CreateProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PostMapping("{id}/amount")
    public ResponseEntity<ProductAmountResponse> addAmountOfProduct(
            @PathVariable Long id,
            @Valid @RequestBody AddedAmountOfProductRequest request
    ) {
        return ResponseEntity.ok(service.addAmountOfProduct(id, request));
    }

    @PutMapping("{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {
        return ResponseEntity.ok(service.update(id, product));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
