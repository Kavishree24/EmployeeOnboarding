package com.abcd.onboarding.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(value = "onboarding")
public class OnboardingEntity {
  @Id
  private String id;
  private String name;
  private  String phoneNo;
  private  String email;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate dateOfBirth;
  private String gender;
  private String designation;
  private BigDecimal salary;

}
