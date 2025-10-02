package com.example.demo.StudentsList;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Student {
    private Long id;
    private String name;
    private String surname;
    private int exam;
    private String mark;
}
