package com.learning.entity.ManyToOne;


import lombok.Data;

@Data
public class EmployeeDTO {


    private Long id;
    private String name;
    private Double salary;

    private Long departmentId;
    private String departmentName;

}
