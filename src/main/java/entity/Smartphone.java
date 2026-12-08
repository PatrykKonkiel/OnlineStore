package entity;

import enums.Accessory;
import enums.Battery;
import enums.PhoneColor;

import java.math.BigDecimal;

public class Smartphone extends Product {
    private Accessory accessory;
    private Battery battery;
    private PhoneColor phoneColor;

    public Smartphone(long id, String name, BigDecimal price, int availableQuantity, Accessory accessory, Battery battery, PhoneColor phoneColor) {
        super(id, name, price, availableQuantity);
        this.accessory = accessory;
        this.battery = battery;
        this.phoneColor = phoneColor;
    }

    @Override
    public BigDecimal finalPrice() {
        return super.finalPrice()
                .add(accessory.getAdditionalPrice())
                .add(battery.getAdditionalPrice())
                .add(phoneColor.getAdditionalPrice());
    }
}
