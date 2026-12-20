package service;

import model.Electronics;
import repository.ElectronicsRepository;

public class ElectronicsService extends ProductService<Electronics>{
    public ElectronicsService(ElectronicsRepository electronicsRepository) {
        super(electronicsRepository);
    }
}
