package service;

import enums.*;
import lombok.RequiredArgsConstructor;
import model.Computer;
import model.Electronics;
import model.Product;
import model.Smartphone;

import java.util.ArrayList;
import java.util.List;

/**
 * Facade providing a single point of access to product operations.
 * Delegates calls to the service  that matches the product type.
 */

@RequiredArgsConstructor
public class ProductFacade {
    private final ComputerService computerService;
    private final SmartphoneService smartphoneService;
    private final ElectronicsService electronicsService;

    /**
     * Adds a product using the service that matches its type.
     *
     * @param product product to add
     */
    public void add(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (product instanceof Computer computer) {
            computerService.add(computer);
        } else if (product instanceof Smartphone smartphone) {
            smartphoneService.add(smartphone);
        } else if (product instanceof Electronics electronics) {
            electronicsService.add(electronics);
        } else {
            throw new IllegalArgumentException("Unsupported product type:" + product.getClass());
        }
    }

    /**
     * Updates the product with the given id
     *
     * @param product new product that will replace the old one
     * @param id      id of product to update
     */
    public void update(Product product, Long id) {
        if (product == null) {
            throw new IllegalArgumentException("Updated product cannot be null");
        }
        if (product instanceof Computer computer) {
            computerService.update(computer, id);
        } else if (product instanceof Smartphone smartphone) {
            smartphoneService.update(smartphone, id);
        } else if (product instanceof Electronics electronics) {
            electronicsService.update(electronics, id);
        } else {
            throw new IllegalArgumentException("Unsupported product type:" + product.getClass());
        }
    }

    /**
     * Deletes the product of the given type and id.
     *
     * @param type class of product
     * @param id   id of product
     */
    public void delete(Class<? extends Product> type, long id) {
        if (type == Computer.class) {
            computerService.delete(id);
        } else if (type == Smartphone.class) {
            smartphoneService.delete(id);
        } else if (type == Electronics.class) {
            electronicsService.delete(id);
        } else {
            throw new IllegalArgumentException("Unsupported product type:" + type);
        }
    }

    /**
     * Retrieves the product of the given type and id
     *
     * @param type type of product
     * @param id   id of product
     * @return product of given id
     */
    public Product get(Class<? extends Product> type, long id) {
        if (type == Computer.class) {
            return computerService.get(id);
        } else if (type == Smartphone.class) {
            return smartphoneService.get(id);
        } else if (type == Electronics.class) {
            return electronicsService.get(id);
        } else {
            throw new IllegalArgumentException("Unsupported product type:" + type);
        }
    }

    /**
     * Returns list of all products
     *
     * @return list of all products from all services
     */
    public List<Product> getAll() {
        List<Product> all = new ArrayList<>();
        all.addAll(computerService.getAll());
        all.addAll(smartphoneService.getAll());
        all.addAll(electronicsService.getAll());
        return all;
    }

    /**
     * Configures the computer with selected components
     *
     * @param id          id of computer
     * @param processor   computer processor
     * @param ram         computer ram
     * @param storage     computer storage
     * @param graphicCard computer graphic card
     * @return configured computer
     */
    public Computer configuredComputer(Long id, Processor processor, Ram ram, Storage storage, GraphicCard graphicCard) {
        return computerService.configure(id, processor, ram, storage, graphicCard);
    }

    /**
     * Configures the smartphone with selected components
     *
     * @param id         if od smartphone
     * @param accessory  accessory of smartphone
     * @param battery    battery of smartphone
     * @param phoneColor phone color
     * @return configured smartphone
     */
    public Smartphone configuredSmartphone(Long id, Accessory accessory, Battery battery, PhoneColor phoneColor) {
        return smartphoneService.configured(id, accessory, battery, phoneColor);
    }
}
