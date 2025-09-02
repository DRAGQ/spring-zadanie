package sk.streetofcode.productordermanagement.service;

import org.springframework.stereotype.Service;
import sk.streetofcode.productordermanagement.api.exception.NotFoundException;
import sk.streetofcode.productordermanagement.api.mapper.DtoMapper;
import sk.streetofcode.productordermanagement.api.request.AddedAmountOfProductRequest;
import sk.streetofcode.productordermanagement.api.request.CreateProductRequest;
import sk.streetofcode.productordermanagement.api.response.ProductAmountResponse;
import sk.streetofcode.productordermanagement.api.response.ProductResponse;
import sk.streetofcode.productordermanagement.entity.Product;
import sk.streetofcode.productordermanagement.repository.ProductJpaRepository;

import java.util.List;

@Service
public class ProductService {
    private final ProductJpaRepository repository;

    public ProductService(ProductJpaRepository repository) {
        this.repository = repository;
    }

    public List<ProductResponse> findAll(String searchText) {
        return repository.findByNameContainingIgnoreCase(searchText)
                .stream()
                .map(DtoMapper::toProductResponse)
                .toList();
    }

    public ProductResponse findById(Long id) {
        Product product = repository.findById(id.intValue())
                .orElseThrow(() -> new NotFoundException("Product with id: " + id + " was not found"));
        return DtoMapper.toProductResponse(product);
    }

    public ProductAmountResponse findAmountById(Long id) {
        Product product = repository.findById(id.intValue())
                .orElseThrow(() -> new NotFoundException("Product with id: " + id + " was not found"));
        return DtoMapper.toProductAmountResponse(product);
    }

    public ProductResponse create(CreateProductRequest request) {
        final Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setAmount(request.getAmount());
        product.setPrice(request.getPrice());

        return DtoMapper.toProductResponse(repository.save(product));
    }

    public ProductAmountResponse addAmountOfProduct(Long id, AddedAmountOfProductRequest request) {
        final Product product = repository.findById(id.intValue())
                .orElseThrow(() -> new NotFoundException("Product with id: " + id + " was not found"));
        product.setAmount(product.getAmount() + request.getAmount());
        return DtoMapper.toProductAmountResponse(repository.save(product));
    }

    public ProductResponse update(Long id, Product product) {
        Product findProduct = repository.findById(id.intValue())
                .orElseThrow(() -> new NotFoundException("Product with id: " + id + " was not found"));
        findProduct.setName(product.getName());
        findProduct.setDescription(product.getDescription());
        findProduct.setPrice(product.getPrice());
        return DtoMapper.toProductResponse(repository.save(findProduct));
    }

    public void delete(Long id) {
        if (repository.existsById(id.intValue())) {
            repository.deleteById(id.intValue());
        } else {
            throw new NotFoundException("Product with id: " + id + " was not found");
        }
    }
}
