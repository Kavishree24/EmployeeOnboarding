package com.abcd.onboarding.service;


import com.abcd.onboarding.ModelMapper.OnboardingMapper;
import com.abcd.onboarding.entity.OnboardingEntity;
import com.abcd.onboarding.repository.OnboardingRepository;
import com.student.model.OnboardingDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OnboardingService {
    private final OnboardingRepository repository;
    private final OnboardingMapper mapper;

    public OnboardingDTO add(OnboardingDTO dto){
        OnboardingEntity entity = mapper.dtoToEntity(dto);
        OnboardingEntity savedEntity = repository.save(entity);
        return mapper.entityToDto(savedEntity);
    }

    public List<OnboardingDTO> getAll(){
        List<OnboardingEntity> entity = repository.findAll();
        List<OnboardingDTO> dtos = new ArrayList<>();

        for (OnboardingEntity entity1 : entity){
            dtos.add(mapper.entityToDto(entity1));
        }
        return dtos;

    }
}
