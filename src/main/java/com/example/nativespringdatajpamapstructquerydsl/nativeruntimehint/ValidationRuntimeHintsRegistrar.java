package com.example.nativespringdatajpamapstructquerydsl.nativeruntimehint;

import com.example.nativespringdatajpamapstructquerydsl.service.TestDataService;
import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;

public class ValidationRuntimeHintsRegistrar implements RuntimeHintsRegistrar {

    @Override
    public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
        // this will let native image build do reflection analysis (@Validated, @Valid, @Transactional)
        hints.reflection().registerType(TestDataService.class, MemberCategory.INVOKE_PUBLIC_METHODS);
    }
}
