package com.example.nativespringdatajpamapstructquerydsl.repository;

import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestDataDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TestDataDetailsRepository extends JpaRepository<TestDataDetails, UUID> {
}
