package service;

import enums.Accessory;
import enums.Battery;
import enums.PhoneColor;
import model.Smartphone;
import repository.SmartphoneRepository;

/**
 * Service for Smartphone
 */
public class SmartphoneService extends ProductService<Smartphone> {
    public SmartphoneService(SmartphoneRepository smartphoneRepository) {
        super(smartphoneRepository);
    }

    /**
     * Creates configured copy of an existing smartphone
     *
     * @param id         id of base smartphone
     * @param accessory  selected accessory
     * @param battery    selected battery
     * @param phoneColor selected phone color
     * @return configured smartphone
     */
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
