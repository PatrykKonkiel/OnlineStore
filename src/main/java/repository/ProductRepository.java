package repository;

import entity.Product;
import lombok.RequiredArgsConstructor;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RequiredArgsConstructor
public class ProductRepository {

    private final Map<Long, Product> products = new LinkedHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public void save(Product product) {
        product.setId(nextId.getAndIncrement());
        products.put(product.getId(), product);
    }

    public void deleteById(long id) {
        products.remove(id);
    }

    public Optional<Product> findById(long id) {
        return Optional.ofNullable(products.get(id));
    }

    public void replace(Product product) {
        products.replace(product.getId(), product);
    }

    public boolean existById(long id) {
        return products.containsKey(id);
    }

    public List<Product> findAll() {
        return List.copyOf(products.values());
    }
}
