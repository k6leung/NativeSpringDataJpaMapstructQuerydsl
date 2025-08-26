package com.example.nativespringdatajpamapstructquerydsl.controller;

import com.example.nativespringdatajpamapstructquerydsl.model.dto.TestDataDto;
import com.example.nativespringdatajpamapstructquerydsl.service.TestDataService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api")
public class TestController {

    private final TestDataService service;

    @PostMapping("/TestDataDto")
    public TestDataDto persistTestDataDto(@RequestBody TestDataDto testDataDto) {
        log.info("[PERSIST] - {}", testDataDto);
        return service.persist(testDataDto);
    }

    @GetMapping("/TestDataDto")
    public List<TestDataDto> getTestDataDto(@RequestParam(value = "strVal")String strVal) {
        return service.findByStrVal(strVal);
    }

    @GetMapping("/TestDataDto/jpql")
    public List<TestDataDto> getTestDataDtoJpql(@RequestParam(value = "strVal")String strVal) {
        return service.findByStrValWithJpql(strVal);
    }

    @GetMapping("/TestDataDto/queryDsl")
    public List<TestDataDto> getTestDataDtoQueryDsl(@RequestParam(value = "strVal")String strVal) {
        return service.findByStrValWithQueryDsl(strVal);
    }

    @GetMapping("/TestDataDto/error")
    public void throwException() {
        service.throwException();
    }

    @PatchMapping("/TestDataDto")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void updateTestDataDto(@RequestBody TestDataDto testDataDto) {
        service.updateTestData(testDataDto);
    }
}
