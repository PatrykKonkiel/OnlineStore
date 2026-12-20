package repository;

import model.Product;
import lombok.RequiredArgsConstructor;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RequiredArgsConstructor
public class ProductRepository<T extends Product> {

    private final Map<Long, T> products = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public void save(T product) {
        product.setId(nextId.getAndIncrement());
        products.put(product.getId(), product);
    }

    public void deleteById(long id) {
        products.remove(id);
    }

    public Optional<T> findById(long id) {
        return Optional.ofNullable(products.get(id));
    }

    public void replace(T product) {
        products.replace(product.getId(), product);
    }

    public boolean existById(long id) {
        return products.containsKey(id);
    }

    public List<T> findAll() {
        return List.copyOf(products.values());
    }
}
