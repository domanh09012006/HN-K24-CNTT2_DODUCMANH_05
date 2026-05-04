package org.example.btkt.service;

import jakarta.transaction.Transactional;
import org.example.btkt.model.ServiceCategory;
import org.example.btkt.model.Vehicle;
import org.example.btkt.repository.ServiceCategoryRepository;
import org.example.btkt.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCategoryService {
    private final ServiceCategoryRepository serviceCategoryRepo;
    private final VehicleRepository vehicleRepo;
    public ServiceCategoryService(ServiceCategoryRepository serviceCategoryRepo, VehicleRepository vehicleRepo) {
        this.serviceCategoryRepo = serviceCategoryRepo;
        this.vehicleRepo = vehicleRepo;
    }
    @Transactional
    public void deleteCategory(ServiceCategory serviceCategory) {
        ServiceCategory category = serviceCategoryRepo.findById(serviceCategory.getId())
                .orElseThrow();
        List<Vehicle> vehicles = vehicleRepo.findAll();
        for (Vehicle v : vehicles) {
            v.setCategory(null);
        }
        vehicleRepo.saveAll(vehicles);
        serviceCategoryRepo.delete(serviceCategory);
}
}



