package service;

import exception.ProductNotFoundException;
import model.Product;
import lombok.RequiredArgsConstructor;
import repository.ProductRepository;

import java.util.List;

/**
 * Generic service providing validation and basic operations
 *
 * @param <T> type of product handled by this service
 */
@RequiredArgsConstructor
public class ProductService<T extends Product> {
    private final ProductRepository<T> productRepository;

    /**
     * Validates and saves a new product
     *
     * @param product product to add
     */
    public void add(T product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (product.getId() != null && productRepository.existById(product.getId())) {
            throw new IllegalArgumentException("Product with this id already exists");
        }
        productRepository.save(product);
    }

    /**
     * Deletes product with given id
     *
     * @param id id of product to delete
     */
    public void delete(Long id) {
        if (!productRepository.existById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }

    /**
     * Replaces product with given id with new one
     *
     * @param updatedProduct new product
     * @param id             id of product to update
     */
    public void update(T updatedProduct, Long id) {
        if (updatedProduct == null) {
            throw new IllegalArgumentException("Updated product cannot be null");
        }
        if (!productRepository.existById(id)) {
            throw new ProductNotFoundException(id);
        }
        updatedProduct.setId(id);
        productRepository.replace(updatedProduct);
    }

    /**
     * Retrieves the product with given id
     *
     * @param id id of product
     * @return product with given id
     */
    public T get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    /**
     * Returns all products of this type
     *
     * @return list of products
     */
    public List<T> getAll() {
        return productRepository.findAll();
    }


}
