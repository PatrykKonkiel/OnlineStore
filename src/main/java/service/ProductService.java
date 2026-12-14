package service;

import entity.Product;
import lombok.RequiredArgsConstructor;
import repository.ProductRepository;

import java.util.List;

@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public void add(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (productRepository.existById(product.getId())) {
            throw new IllegalArgumentException("Product with this id already exist");
        }
        productRepository.save(product);
    }

    public void delete(long id) {
        if (!productRepository.existById(id)) {
            throw new IllegalArgumentException("Product with this id does not exist");
        }
        productRepository.deleteById(id);
    }

    public void update(Product updatedProduct) {
        if (updatedProduct == null) {
            throw new IllegalArgumentException("Updated product cannot be null");
        }
        if (!productRepository.existById(updatedProduct.getId())) {
            throw new IllegalArgumentException("Product with this id does not exist");
        }
        productRepository.replace(updatedProduct);
    }

    public Product get(long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product with this id does not exist"));
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }


}
