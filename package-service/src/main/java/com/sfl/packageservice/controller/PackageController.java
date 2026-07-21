package com.sfl.packageservice.controller;

import com.sfl.packageservice.dto.PackageDTO;
import com.sfl.packageservice.entity.PackageEntity;
import com.sfl.packageservice.service.PackageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packages")
public class PackageController {

    private final PackageService service;

    public PackageController(PackageService service) {
        this.service = service;
    }

    @PostMapping
    public PackageEntity createPackage(@RequestBody PackageDTO dto) {
        return service.createPackage(dto);
    }

    @GetMapping
    public List<PackageEntity> getAllPackages() {
        return service.getAllPackages();
    }

    @GetMapping("/{id}")
    public PackageEntity getPackage(@PathVariable Long id) {
        return service.getPackageById(id);
    }

    @PutMapping("/{id}")
    public PackageEntity updatePackage(@PathVariable Long id,
                                       @RequestBody PackageDTO dto) {
        return service.updatePackage(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deletePackage(@PathVariable Long id) {
        service.deletePackage(id);
        return "Package deleted successfully";
    }
}