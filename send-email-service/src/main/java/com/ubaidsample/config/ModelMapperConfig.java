package com.ubaidsample.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    /*public DestinationDTO convertToDto(SourceEntity source) {
        return modelMapper.map(source, DestinationDTO.class);
    }*/
}