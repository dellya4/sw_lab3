package com.example.demo.TaskManager;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    Long id;
    String name;
    String deadlineDate;
    boolean isCompleted;
}
