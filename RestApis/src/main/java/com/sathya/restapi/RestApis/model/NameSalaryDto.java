package com.sathya.restapi.RestApis.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class NameSalaryDto {
 private String name;
 private double salary;
}
