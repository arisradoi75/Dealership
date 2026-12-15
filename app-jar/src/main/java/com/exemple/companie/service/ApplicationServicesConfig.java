package com.exemple.companie.service;

import com.exemple.companie.domain.DDD;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScan.Filter;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

// Domeniul nu știe de Spring (nu are @Service). Aici îi spunem lui Spring:
// "caută în domain orice clasă etichetată @DDD.DomainService și fă-o bean".
@Configuration
@ComponentScan(
        basePackages = "com.exemple.companie.domain",
        useDefaultFilters = false,
        includeFilters = @Filter(type = FilterType.ANNOTATION, classes = DDD.DomainService.class))
class ApplicationServicesConfig {
}
