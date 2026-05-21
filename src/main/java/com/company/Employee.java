package com.company;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@ToString(exclude = {"id"})
public class Employee {
    private String id;
    private String fullName;
    private int age;
    private String position;
    private double salary;
    private String gender;
}
