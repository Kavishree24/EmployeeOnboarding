package com.abcd.onboarding.repository;

import com.abcd.onboarding.entity.OnboardingEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OnboardingRepository extends MongoRepository<OnboardingEntity,String> {
}
