package org.example.btkt.config;

import org.example.btkt.model.ServiceCategory;
import org.example.btkt.model.Vehicle;
import org.example.btkt.repository.ServiceCategoryRepository;
import org.example.btkt.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {
    private VehicleRepository vehicleRepo;
    private ServiceCategoryRepository categoryRepo;
    public DataSeeder(VehicleRepository vehicleRepo, ServiceCategoryRepository categoryRepo) {
        this.vehicleRepo = vehicleRepo;
        this.categoryRepo = categoryRepo;
    }
    @Override
    public void run(String... args) {
        if(categoryRepo.count()==0){
            ServiceCategory bike = new ServiceCategory("Bike", 100000);
            ServiceCategory car = new ServiceCategory("Car", 100000);
            ServiceCategory vip = new ServiceCategory("VIP", 100000);
            categoryRepo.saveAll(List.of(bike, car, vip));
            for(int i = 1; i <= 10; i++){
                Vehicle vehicle = new Vehicle();
                vehicle.setLicensePlate("ABC-123"+i);
                vehicle.setDriverName("Driver "+i);vehicle.setJoinDate(LocalDate.now().minusDays(1));
                vehicle.setActive(true);
                if (i<=4) vehicle.setCategory(bike);
                else if (i<=7) vehicle.setCategory(car);
                else vehicle.setCategory(vip);
                vehicleRepo.save(vehicle);
            }

        }
    }
}
