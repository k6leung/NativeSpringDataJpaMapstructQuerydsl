package com.example.nativespringdatajpamapstructquerydsl.model.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;
import java.util.List;

@Data
@NoArgsConstructor
public class BadRequestResponse {

    private Map<String, List<String>> errors;
}
