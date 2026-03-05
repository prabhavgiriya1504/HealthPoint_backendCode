package com.HealthPoint.repo.DoctorCollaborationRepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HealthPoint.entity.DoctorCollaborationEntity.DoctorProfileEntity;

public interface DoctorProfileRepo  extends JpaRepository<DoctorProfileEntity, Integer> {

	boolean existsByLicenseNumber(String licenseNumber);


}
