import cli.CommandLineInterface;
import enums.GraphicCard;
import enums.Processor;
import enums.Ram;
import enums.Storage;
import model.Computer;
import model.Product;
import repository.ComputerRepository;
import repository.ElectronicsRepository;
import repository.OrderRepository;
import repository.SmartphoneRepository;
import service.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        ComputerService computerService = new ComputerService(new ComputerRepository());
        SmartphoneService smartphoneService = new SmartphoneService(new SmartphoneRepository());
        ElectronicsService electronicsService = new ElectronicsService(new ElectronicsRepository());
        ProductFacade productFacade = new ProductFacade(computerService, smartphoneService, electronicsService);
        OrderProcessor orderProcessor = new OrderProcessor(productFacade);
        OrderService orderService = new OrderService(new OrderRepository());
        CartService cartService = new CartService(productFacade,orderProcessor,orderService);
        CommandLineInterface commandLineInterface = new CommandLineInterface(productFacade,cartService,orderProcessor);
        Product computer = new Computer("ble ", BigDecimal.valueOf(1000),
                5, Processor.AMD_RYZEN_5, Ram.GB_32, Storage.GB_512,
                GraphicCard.RTX_4070);

        Product computer1 = new Computer("bleeeee ", BigDecimal.valueOf(1000),
                5, Processor.AMD_RYZEN_5, Ram.GB_32, Storage.GB_512,
                GraphicCard.RTX_4070);
        productFacade.add(computer);
//        productFacade.update(computer1,1L);
        commandLineInterface.start();
    }
}
