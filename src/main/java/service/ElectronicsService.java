package service;

import model.Electronics;
import repository.ElectronicsRepository;

/**
 * Service for electronics
 */
public class ElectronicsService extends ProductService<Electronics> {
    public ElectronicsService(ElectronicsRepository electronicsRepository) {
        super(electronicsRepository);
    }
}
