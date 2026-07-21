package com.sfl.packageservice.service;

import com.sfl.packageservice.dto.PackageDTO;
import com.sfl.packageservice.entity.PackageEntity;

import java.util.List;

public interface PackageService {

    PackageEntity createPackage(PackageDTO dto);

    List<PackageEntity> getAllPackages();

    PackageEntity getPackageById(Long id);

    PackageEntity updatePackage(Long id, PackageDTO dto);

    void deletePackage(Long id);

}