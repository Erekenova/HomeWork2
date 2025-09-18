package org.example;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Students {
    private int id;
    private String name;
    private int age;
    private int grade;
}
