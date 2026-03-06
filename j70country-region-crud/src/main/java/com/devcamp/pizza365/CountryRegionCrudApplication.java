package com.devcamp.pizza365;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.devcamp.pizza365.model.Drink;
import com.devcamp.pizza365.model.Menu;
import com.devcamp.pizza365.model.Voucher;
import com.devcamp.pizza365.repository.DrinkRepository;
import com.devcamp.pizza365.repository.MenuRepository;
import com.devcamp.pizza365.repository.VoucherRepository;

@SpringBootApplication
public class CountryRegionCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(CountryRegionCrudApplication.class, args);
	}
	@Bean
CommandLineRunner initDatabase(VoucherRepository voucherRepository, 
                               DrinkRepository drinkRepository, 
                               MenuRepository menuRepository) {
    return args -> {
        // 1. Nạp dữ liệu Voucher
        if (voucherRepository.count() == 0) {
            Voucher v1 = new Voucher(); v1.setVoucherCode("GIAM10"); v1.setDiscount(10);
            Voucher v2 = new Voucher(); v2.setVoucherCode("GIAM20"); v2.setDiscount(20);
            voucherRepository.saveAll(List.of(v1, v2));
            System.out.println(">> Đã nạp dữ liệu Voucher mẫu");
        }

        // 2. Nạp dữ liệu Drink
        if (drinkRepository.count() == 0) {
            Drink d1 = new Drink(); d1.setDrinkCode("COCA"); d1.setDrinkName("Coca Cola"); d1.setPrice(15000);
            Drink d2 = new Drink(); d2.setDrinkCode("PEPSI"); d2.setDrinkName("Pepsi"); d2.setPrice(15000);
            drinkRepository.saveAll(List.of(d1, d2));
            System.out.println(">> Đã nạp dữ liệu Drink mẫu");
        }

        // 3. Nạp dữ liệu Menu (Pizza Size)
        if (menuRepository.count() == 0) {
            Menu m1 = new Menu(); m1.setSize("S"); m1.setDiameter(20); m1.setGrilledBeef(2); m1.setSalad(1); m1.setDrinkAmount(2); m1.setPrice(150000);
            Menu m2 = new Menu(); m2.setSize("M"); m2.setDiameter(25); m2.setGrilledBeef(4); m2.setSalad(2); m2.setDrinkAmount(3); m2.setPrice(200000);
            menuRepository.saveAll(List.of(m1, m2));
            System.out.println(">> Đã nạp dữ liệu Menu mẫu");
        }
    };
}

}
