package com.example.nativespringdatajpamapstructquerydsl.repository;

import com.example.nativespringdatajpamapstructquerydsl.model.entity.QTestData;
import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestData;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public class TestDataQueryDslRepositoryImpl implements TestDataQueryDslRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<TestData> findByStrValWithQueryDsl(String strVal) {
        JPAQueryFactory queryFactory = new JPAQueryFactory(em);

        EntityGraph<TestData> entityGraph = em.createEntityGraph(TestData.class);
        entityGraph.addAttributeNodes("detailsList");

        JPAQuery<TestData> query = queryFactory
                .selectFrom(QTestData.testData)
                .where(QTestData.testData.strVal.eq(strVal));

        query.setHint("jakarta.persistence.fetchgraph", entityGraph);

        return query.fetch();
    }
}
