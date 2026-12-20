package service;

import enums.*;
import lombok.RequiredArgsConstructor;
import model.Computer;
import model.Electronics;
import model.Product;
import model.Smartphone;

import java.util.ArrayList;
import java.util.List;


@RequiredArgsConstructor
public class ProductFacade {
    private final ComputerService computerService;
    private final SmartphoneService smartphoneService;
    private final ElectronicsService electronicsService;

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

    public List<Product> getAll() {
        List<Product> all = new ArrayList<>();
        all.addAll(computerService.getAll());
        all.addAll(smartphoneService.getAll());
        all.addAll(electronicsService.getAll());
        return all;
    }

    public Computer configuredComputer(Long id, Processor processor, Ram ram, Storage storage, GraphicCard graphicCard) {
        return computerService.configure(id, processor, ram, storage, graphicCard);
    }

    public Smartphone configuredSmartphone(Long id, Accessory accessory, Battery battery, PhoneColor phoneColor) {
        return smartphoneService.configured(id, accessory, battery, phoneColor);
    }
}
