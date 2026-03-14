package com.stock;

import com.stock.service.StockServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockClientApplication implements CommandLineRunner {

	private final StockServiceImpl stockService;

    public StockClientApplication(StockServiceImpl stockService) {
        this.stockService = stockService;
    }

    public static void main(String[] args) {
		SpringApplication.run(StockClientApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("hey there");
        stockService.suscribeStockPrice("TSLA");

	}
}


