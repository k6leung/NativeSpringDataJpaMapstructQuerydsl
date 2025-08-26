package com.example.nativespringdatajpamapstructquerydsl.nativeruntimehint;

import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestData;
import com.example.nativespringdatajpamapstructquerydsl.model.entity.TestDataDetails;
import com.example.nativespringdatajpamapstructquerydsl.repository.TestDataDetailsRepository;
import com.example.nativespringdatajpamapstructquerydsl.repository.TestDataQueryDslRepository;
import com.example.nativespringdatajpamapstructquerydsl.repository.TestDataQueryDslRepositoryImpl;
import com.example.nativespringdatajpamapstructquerydsl.repository.TestDataRepository;
import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;

import java.util.UUID;

public class SpringDataJpaRuntimeHintsRegistrar implements RuntimeHintsRegistrar {
    @Override
    public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
        hints.reflection().registerType(TestData.class, MemberCategory.INVOKE_PUBLIC_METHODS);
        hints.reflection().registerType(TestDataDetails.class, MemberCategory.INVOKE_PUBLIC_METHODS);
        // not sure why hibernate wants to instantiate UUID[], guess because its PK of TestDataDetails...
        hints.reflection().registerType(UUID[].class, MemberCategory.INVOKE_DECLARED_CONSTRUCTORS);

        hints.reflection().registerType(TestDataRepository.class, MemberCategory.INVOKE_PUBLIC_METHODS);
        hints.reflection().registerType(TestDataDetailsRepository.class, MemberCategory.INVOKE_PUBLIC_METHODS);

        hints.reflection().registerType(TestDataQueryDslRepository.class, MemberCategory.INVOKE_PUBLIC_METHODS);
        hints.reflection().registerType(TestDataQueryDslRepositoryImpl.class,  MemberCategory.INVOKE_PUBLIC_METHODS);
    }
}
