package com.sfl.packageservice.repository;

import com.sfl.packageservice.entity.PackageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PackageRepository extends JpaRepository<PackageEntity, Long> {

    Optional<PackageEntity> findByPackageId(String packageId);

}