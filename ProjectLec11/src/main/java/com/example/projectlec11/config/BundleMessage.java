package com.example.projectlec11.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Component;


//لبكبلس دل عشان نعرف الspring فين مكان الرسايل
@Component
public class BundleMessage {
    private final String UTF_8 ="UTF-8";

    @Value("${spring.messages.baseName}")
    private String baseName;

    @Bean
    public ResourceBundleMessageSource messageSource(){
        ResourceBundleMessageSource  source =new ResourceBundleMessageSource();
        source.setBasename(baseName);
        source.setDefaultEncoding(UTF_8);
        return source;
    }
}
