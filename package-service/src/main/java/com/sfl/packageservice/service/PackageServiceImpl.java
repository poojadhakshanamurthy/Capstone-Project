package com.sfl.packageservice.service;

import com.sfl.packageservice.dto.PackageDTO;
import com.sfl.packageservice.entity.PackageEntity;
import com.sfl.packageservice.exception.PackageNotFoundException;
import com.sfl.packageservice.repository.PackageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageServiceImpl implements PackageService {

    private final PackageRepository repository;

    public PackageServiceImpl(PackageRepository repository) {
        this.repository = repository;
    }

    @Override
    public PackageEntity createPackage(PackageDTO dto) {



        PackageEntity pkg = new PackageEntity();

        pkg.setPackageId(dto.getPackageId());
        pkg.setSenderName(dto.getSenderName());
        pkg.setReceiverName(dto.getReceiverName());
        pkg.setSenderAddress(dto.getSenderAddress());
        pkg.setReceiverAddress(dto.getReceiverAddress());
        pkg.setWeight(dto.getWeight());

        pkg.setStatus("CREATED");

        return repository.save(pkg);
    }

    @Override
    public List<PackageEntity> getAllPackages() {
        return repository.findAll();
    }

    @Override
    public PackageEntity getPackageById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PackageNotFoundException("Package not found"));
    }

    @Override
    public PackageEntity updatePackage(Long id, PackageDTO dto) {

        PackageEntity pkg = getPackageById(id);

        pkg.setSenderName(dto.getSenderName());
        pkg.setReceiverName(dto.getReceiverName());
        pkg.setSenderAddress(dto.getSenderAddress());
        pkg.setReceiverAddress(dto.getReceiverAddress());
        pkg.setWeight(dto.getWeight());

        return repository.save(pkg);
    }

    @Override
    public void deletePackage(Long id) {

        PackageEntity pkg = getPackageById(id);
        repository.delete(pkg);
    }
}