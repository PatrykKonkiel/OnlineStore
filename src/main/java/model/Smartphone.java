package model;

import enums.Accessory;
import enums.Battery;
import enums.PhoneColor;
import exception.MissingComponentsException;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Smartphone extends Product {
    private Accessory accessory;
    private Battery battery;
    private PhoneColor phoneColor;

    public Smartphone(String name, BigDecimal price, int availableQuantity, Accessory accessory, Battery battery, PhoneColor phoneColor) {
        super(name, price, availableQuantity);
        if(accessory==null||battery==null||phoneColor==null){
            throw new MissingComponentsException();
        }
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

    @Override
    public String descripiton() {
        return super.descripiton() + " [" + accessory.getDescription() + ", "
                + battery.getDisplayName() + ", " + phoneColor.getDisplayName() + "]";
    }
}
