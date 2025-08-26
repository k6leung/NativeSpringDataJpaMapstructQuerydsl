package com.example.nativespringdatajpamapstructquerydsl.repository;

import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestData;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface TestDataRepository extends JpaRepository<TestData, UUID>, TestDataQueryDslRepository {

    @EntityGraph(
            attributePaths = {
                    "detailsList"
            })
    List<TestData> findByStrVal(String strVal);

    @EntityGraph(
            attributePaths = {
                    "detailsList"
            })
    @Query(value = """
        select td
        from TestData td
        where td.strVal = :strVal
""")
    List<TestData> findByStrValWithJpql(@Param("strVal")String strVal);
}
