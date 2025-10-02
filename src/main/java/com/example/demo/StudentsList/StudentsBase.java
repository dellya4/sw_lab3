package com.example.demo.StudentsList;
import lombok.Getter;
import java.util.List;
import java.util.ArrayList;

public class StudentsBase {
    @Getter
    static List<Student> students = new ArrayList<>();
    private static long id = 1L;

    static void addStudent(Student student) {
        student.setId(id++);
        students.add(student);
        if (student.getExam() >= 90 ) {
            student.setMark("A");
        } else if (student.getExam() >= 75) {
            student.setMark("B");
        } else if (student.getExam() >= 60) {
            student.setMark("C");
        } else if (student.getExam() >= 50) {
            student.setMark("D");
        } else {
            student.setMark("F");
        }
    }
}
