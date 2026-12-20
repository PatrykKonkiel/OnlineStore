package service;

import enums.Accessory;
import enums.Battery;
import enums.PhoneColor;
import model.Smartphone;
import repository.SmartphoneRepository;

public class SmartphoneService extends ProductService<Smartphone> {
    public SmartphoneService(SmartphoneRepository smartphoneRepository) {
        super(smartphoneRepository);
    }

    public Smartphone configured(Long id, Accessory accessory, Battery battery, PhoneColor phoneColor) {
        Smartphone base = get(id);
        Smartphone configured = new Smartphone(base.getName(),
                base.getPrice(),
                base.getAvailableQuantity(),
                accessory,
                battery,
                phoneColor);
        configured.setId(id);
        return configured;
    }
}
