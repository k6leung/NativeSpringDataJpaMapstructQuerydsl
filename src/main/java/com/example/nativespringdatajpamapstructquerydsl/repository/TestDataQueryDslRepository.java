package com.example.nativespringdatajpamapstructquerydsl.repository;

import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestData;

import java.util.List;

public interface TestDataQueryDslRepository {

    List<TestData> findByStrValWithQueryDsl(String strVal);
}
