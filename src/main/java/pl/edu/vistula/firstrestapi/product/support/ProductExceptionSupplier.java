package pl.edu.vistula.firstrestapi.product.support;

import java.util.function.Supplier;
import pl.edu.vistula.firstrestapi.product.support.exception.ProductNotFoundException;

public class ProductExceptionSupplier {

    public static Supplier<ProductNotFoundException> productNotFound(Long id) {
        return () -> new ProductNotFoundException(id);
    }
}
