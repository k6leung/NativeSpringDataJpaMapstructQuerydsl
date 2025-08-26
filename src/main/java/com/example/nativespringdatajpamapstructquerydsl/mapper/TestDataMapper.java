package com.example.nativespringdatajpamapstructquerydsl.mapper;

import com.example.nativespringdatajpamapstructquerydsl.model.dto.TestDataDto;
import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestData;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = TestDataDetailsMapper.class,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TestDataMapper {

    @Mapping(target = "detailsDtoList", source = "detailsList")
    TestDataDto mapData(TestData data);

    @InheritInverseConfiguration
    @Mapping(target = "id",  ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "detailsList", ignore = true)
    TestData mapForPersist(TestDataDto dto);

    @InheritInverseConfiguration
    @Mapping(target = "id",  ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "detailsList", ignore = true)
    void mapForUpdate(TestDataDto dto, @MappingTarget TestData testData);
}
