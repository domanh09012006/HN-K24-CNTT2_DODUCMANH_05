package org.example.btkt.controller;

import jakarta.validation.Valid;
import org.example.btkt.model.ServiceCategory;
import org.example.btkt.model.Vehicle;
import org.example.btkt.repository.ServiceCategoryRepository;
import org.example.btkt.repository.VehicleRepository;
import org.example.btkt.util.FileUpLoadUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {
    private final VehicleRepository vehicleRepo;
    private final ServiceCategoryRepository serviceCategoryRepo;
    public VehicleController(VehicleRepository vehicleRepo, ServiceCategoryRepository serviceCategoryRepo) {
        this.vehicleRepo = vehicleRepo;
        this.serviceCategoryRepo = serviceCategoryRepo;
    }
    @GetMapping()
    public String list(@RequestParam(required = false) String keyword,@RequestParam(required = false) Long categoryId,@RequestParam(defaultValue = "0") int page,Model model) {
        Pageable pageable = PageRequest.of(page,5);
        Page<Vehicle> vehicles = vehicleRepo.search(keyword,categoryId,pageable);
        model.addAttribute("vehicles",vehicles);
        model.addAttribute("categoryId",categoryId);
        model.addAttribute("keyword",keyword);
        model.addAttribute("categories",serviceCategoryRepo.findAll());
        return "list";
    }
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("vehicle",new Vehicle());
        model.addAttribute("categories",serviceCategoryRepo.findAll());
        return "form";
    }
    @GetMapping("/save")
    public String save(@Valid @ModelAttribute Vehicle vehicle, BindingResult result, @RequestParam("file")MultipartFile file, Model model) throws Exception {
        if (result.hasErrors()) {
            model.addAttribute("categories",serviceCategoryRepo.findAll());
            return "form";
        }
        if (!file.isEmpty()) {
            vehicle.setVehicleImage(FileUpLoadUtil.saveFile(file));
        }
        vehicleRepo.save(vehicle);
        return "redirect:/vehicles";

    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model) {
        vehicleRepo.deleteById(id);
        return "redirect:/vehicles";
    }
}
