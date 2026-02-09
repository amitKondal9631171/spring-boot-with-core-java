package com.learning.entity.ManyToOne;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "departments")
public  class Department {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @Override
    public String toString() {
        return "Department{id=" + id + ", name='" + name + "'}";
    }
}