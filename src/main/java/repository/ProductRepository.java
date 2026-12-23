package repository;

import model.Product;
import lombok.RequiredArgsConstructor;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Generic repository of products
 * Stores products in map keyed by id that is assigned by itself
 *
 * @param <T> type of product stored in repository
 */
@RequiredArgsConstructor
public class ProductRepository<T extends Product> {

    private final Map<Long, T> products = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    /**
     * Assigns id to product and stores it
     *
     * @param product product to save
     */
    public void save(T product) {
        product.setId(nextId.getAndIncrement());
        products.put(product.getId(), product);
    }

    /**
     * Deletes product by id
     *
     * @param id id of product to delete
     */
    public void deleteById(long id) {
        products.remove(id);
    }

    /**
     * Finds product by its id
     *
     * @param id id of product to find
     * @return product found with given id
     */
    public Optional<T> findById(long id) {
        return Optional.ofNullable(products.get(id));
    }

    /**
     * Replaces stored product that has the same id
     *
     * @param product new product
     */
    public void replace(T product) {
        products.replace(product.getId(), product);
    }

    /**
     * Checks whether product with given id exist
     *
     * @param id id of product to check
     * @return true if product exists and false if it does not exist
     */
    public boolean existById(long id) {
        return products.containsKey(id);
    }

    /**
     * Returns all stored products
     *
     * @return copy of product list
     */
    public List<T> findAll() {
        return List.copyOf(products.values());
    }
}
