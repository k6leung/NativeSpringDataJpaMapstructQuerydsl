package com.example.nativespringdatajpamapstructquerydsl.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "test_data")
public class TestData {

    @Id
    // use db generated value (see pk default value)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    private String strVal;

    @Version
    private Integer version;

    @OneToMany(cascade = CascadeType.PERSIST, fetch = FetchType.LAZY, mappedBy = "data")
    private List<TestDataDetails> detailsList;
}
