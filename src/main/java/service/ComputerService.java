package service;

import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import model.Computer;
import repository.ComputerRepository;

public class ComputerService extends ProductService<Computer> {
    public ComputerService(ComputerRepository computerRepository) {
        super(computerRepository);
    }

    public Computer configure(Long id, Processor processor, Ram ram, Storage storage, GraphicCard graphicCard) {
        Computer base = get(id);
        Computer configured = new Computer(base.getName(),
                base.getPrice(),
                base.getAvailableQuantity(),
                processor,
                ram,
                storage,
                graphicCard);
        configured.setId(id);
        return configured;
    }
}
