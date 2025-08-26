package com.example.nativespringdatajpamapstructquerydsl.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TestDataDto {

    @NotNull
    private UUID id;
    @NotEmpty
    private String strVal;
    private List<TestDataDetailsDto> detailsDtoList;
}
