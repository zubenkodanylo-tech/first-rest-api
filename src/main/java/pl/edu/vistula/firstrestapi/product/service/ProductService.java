package pl.edu.vistula.firstrestapi.product.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.edu.vistula.firstrestapi.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestapi.product.api.request.UpdateProductRequest;
import pl.edu.vistula.firstrestapi.product.api.response.ProductResponse;
import pl.edu.vistula.firstrestapi.product.domain.Product;
import pl.edu.vistula.firstrestapi.product.repository.ProductRepository;
import pl.edu.vistula.firstrestapi.product.support.ProductExceptionSupplier;
import pl.edu.vistula.firstrestapi.product.support.ProductMapper;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse create(ProductRequest request) {
        Product saved = repository.save(mapper.toProduct(request));
        return mapper.toItemResponse(saved);
    }

    public ProductResponse find(Long id) {
        return mapper.toItemResponse(findProduct(id));
    }

    public List<ProductResponse> findAll() {
        return repository.findAll().stream().map(mapper::toItemResponse).toList();
    }

    @Transactional
    public ProductResponse update(Long id, UpdateProductRequest request) {
        Product product = findProduct(id);
        ProductResponse previous = mapper.updateProduct(product, request);
        repository.save(product);
        return previous;
    }

    @Transactional
    public void delete(Long id) {
        Product product = findProduct(id);
        repository.delete(product);
    }

    private Product findProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
    }
}
