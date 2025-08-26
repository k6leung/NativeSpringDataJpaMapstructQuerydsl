package com.example.nativespringdatajpamapstructquerydsl.service;

import com.example.nativespringdatajpamapstructquerydsl.exception.TestException;
import com.example.nativespringdatajpamapstructquerydsl.mapper.TestDataDetailsMapper;
import com.example.nativespringdatajpamapstructquerydsl.mapper.TestDataMapper;
import com.example.nativespringdatajpamapstructquerydsl.model.dto.TestDataDetailsDto;
import com.example.nativespringdatajpamapstructquerydsl.model.dto.TestDataDto;
import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestData;
import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestDataDetails;
import com.example.nativespringdatajpamapstructquerydsl.repository.TestDataDetailsRepository;
import com.example.nativespringdatajpamapstructquerydsl.repository.TestDataRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Slf4j
@Service
@Validated
@RequiredArgsConstructor
public class TestDataService {

    private final TestDataRepository dataRepository;

    private final TestDataDetailsRepository detailsRepository;

    private final TestDataMapper dataMapper;

    private final TestDataDetailsMapper detailsMapper;


    @Transactional
    public TestDataDto persist(TestDataDto testDataDto) {
        TestData data = dataMapper.mapForPersist(testDataDto);
        data = dataRepository.saveAndFlush(data);

        List<TestDataDetailsDto> detailsDtoList = testDataDto.getDetailsDtoList();

        if((detailsDtoList != null) && (!detailsDtoList.isEmpty())) {
            List<TestDataDetails> detailsList = detailsMapper.mapDetailsListForPersist(detailsDtoList);
            for(TestDataDetails testDataDetails : detailsList) {
                testDataDetails.setData(data);
            }

            detailsRepository.saveAll(detailsList);
        }

        testDataDto.setId(data.getId());
        log.info("[PERSIST] - after persist: {}", testDataDto);
        return testDataDto;
    }

    public List<TestDataDto> findByStrVal(String strVal) {
        return dataRepository.findByStrVal(strVal)
                .stream()
                .map(dataMapper::mapData)
                .toList();
    }

    public List<TestDataDto> findByStrValWithJpql(String strVal) {
        return dataRepository.findByStrVal(strVal)
                .stream()
                .map(dataMapper::mapData)
                .toList();
    }

    public List<TestDataDto> findByStrValWithQueryDsl(String strVal) {
        return dataRepository.findByStrValWithQueryDsl(strVal)
                .stream()
                .map(dataMapper::mapData)
                .toList();
    }

    public void throwException() {
        throw new TestException("test");
    }

    @Transactional
    public void updateTestData(@Valid TestDataDto testDataDto) {
        TestData dataFromDb = dataRepository.findById(testDataDto.getId())
                .orElseThrow(EntityNotFoundException::new);

        dataMapper.mapForUpdate(testDataDto, dataFromDb);
        dataRepository.save(dataFromDb);
    }
}
