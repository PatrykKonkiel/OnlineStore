package service;

import model.Smartphone;
import repository.SmartphoneRepository;

public class SmartphoneService extends ProductService<Smartphone>{
    public SmartphoneService(SmartphoneRepository smartphoneRepository) {
        super(smartphoneRepository);
    }
}
