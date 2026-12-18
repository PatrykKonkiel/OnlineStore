package service;

import model.Computer;
import repository.ComputerRepository;
import repository.ProductRepository;

public class ComputerService extends ProductService<Computer>{
    public ComputerService(ComputerRepository computerRepository) {
        super(computerRepository);
    }
}
