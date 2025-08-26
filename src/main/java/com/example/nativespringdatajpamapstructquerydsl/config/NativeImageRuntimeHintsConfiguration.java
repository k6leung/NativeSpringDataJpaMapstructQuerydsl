package com.example.nativespringdatajpamapstructquerydsl.config;

import com.example.nativespringdatajpamapstructquerydsl.nativeruntimehint.ResourceRuntimeHintsRegistrar;
import com.example.nativespringdatajpamapstructquerydsl.nativeruntimehint.SpringDataJpaRuntimeHintsRegistrar;
import com.example.nativespringdatajpamapstructquerydsl.nativeruntimehint.ValidationRuntimeHintsRegistrar;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportRuntimeHints;

@Configuration
@ImportRuntimeHints(value = {ResourceRuntimeHintsRegistrar.class, SpringDataJpaRuntimeHintsRegistrar.class, ValidationRuntimeHintsRegistrar.class})
public class NativeImageRuntimeHintsConfiguration {
}
