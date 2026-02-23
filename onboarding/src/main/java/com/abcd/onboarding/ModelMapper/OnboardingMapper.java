package com.abcd.onboarding.ModelMapper;


import com.abcd.onboarding.entity.OnboardingEntity;
import com.student.model.OnboardingDTO;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OnboardingMapper {
    private final ModelMapper modelMapper;

    public OnboardingEntity dtoToEntity(OnboardingDTO dto){
        return modelMapper.map(dto, OnboardingEntity.class);
    }

    public OnboardingDTO entityToDto(OnboardingEntity entity){
        return modelMapper.map(entity, OnboardingDTO.class);
    }


}
