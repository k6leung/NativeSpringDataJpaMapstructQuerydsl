package com.example.nativespringdatajpamapstructquerydsl.mapper;

import com.example.nativespringdatajpamapstructquerydsl.model.dto.TestDataDetailsDto;
import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestData;
import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestDataDetails;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TestDataDetailsMapper {

    TestDataDetailsDto mapDetails(TestDataDetails testDataDetails);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "data", ignore = true)
    TestDataDetails mapForPersist(TestDataDetailsDto testDataDetailsDto);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "data", ignore = true)
    void mapForUpdate(TestDataDetailsDto testDataDetailsDto, @MappingTarget TestDataDetails testDataDetails);

    List<TestDataDetails> mapDetailsListForPersist(List<TestDataDetailsDto> testDataDetailDtoList);
}
