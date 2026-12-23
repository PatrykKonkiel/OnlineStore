package model;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import exception.MissingComponentsException;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Computer extends Product {
    private Processor processor;
    private Ram ram;
    private Storage storage;
    private GraphicCard graphicCard;

    public Computer(String name, BigDecimal price, int availableQuantity, Processor processor, Ram ram, Storage storage, GraphicCard graphicCard) {
        super(name, price, availableQuantity);
        if (processor == null || ram == null || storage == null || graphicCard == null) {
            throw new MissingComponentsException();
        }
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.graphicCard = graphicCard;
    }

    @Override
    public BigDecimal finalPrice() {
        return super.finalPrice()
                .add(processor.getAdditionalPrice())
                .add(ram.getAdditionalPrice())
                .add(storage.getAdditionalPrice())
                .add(graphicCard.getAdditionalPrice());

    }

    @Override
    public String descripiton() {
        return super.descripiton() + " [" + processor.getDisplayName() + ", " + ram.getDisplayName()
                + ", " + storage.getDisplayName() + ", " + graphicCard.getDisplayName() + "]";
    }
}
