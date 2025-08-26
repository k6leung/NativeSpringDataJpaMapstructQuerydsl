package com.example.nativespringdatajpamapstructquerydsl.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestDataDetailsDto {

     private UUID id;
     private BigDecimal decimalVal;
}
