package service;

import model.Product;
import lombok.RequiredArgsConstructor;
import repository.ProductRepository;

import java.util.List;

@RequiredArgsConstructor
public class ProductService<T extends Product> {
    private final ProductRepository<T> productRepository;

    public void add(T product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (product.getId() !=null && productRepository.existById(product.getId())){
            throw new IllegalArgumentException("Product with this id already exists");
        }
        productRepository.save(product);
    }

    public void delete(Long id) {
        if (!productRepository.existById(id)) {
            throw new IllegalArgumentException("Product with this id does not exist");
        }
        productRepository.deleteById(id);
    }

    public void update(T updatedProduct, Long id) {
        if (updatedProduct == null) {
            throw new IllegalArgumentException("Updated product cannot be null");
        }
        if (!productRepository.existById(id)) {
            throw new IllegalArgumentException("Product with this id does not exist");
        }
        updatedProduct.setId(id);
        productRepository.replace(updatedProduct);
    }

    public Product get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product with this id does not exist"));
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }


}
