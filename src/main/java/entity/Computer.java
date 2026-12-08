package entity;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import lombok.Getter;

import java.math.BigDecimal;
@Getter
public class Computer extends Product{
    private Processor processor;
    private Ram ram;
    private Storage storage;
    private GraphicCard graphicCard;

    public Computer(long id, String name, BigDecimal price, int availableQuantity, Processor processor,Ram ram,Storage storage, GraphicCard graphicCard) {
        super(id, name, price, availableQuantity);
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
}
