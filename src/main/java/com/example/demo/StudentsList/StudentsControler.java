package com.example.demo.StudentsList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentsControler {

    @GetMapping(value = "/")
    public String toStudentsList() {
        return "redirect:/students";
    }

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", StudentsBase.getStudents());
        return "SL/studentsSL";
    }

    @GetMapping("/addstudent")
    public String addStudentForm() {
        return "SL/addstudentSL";
    }

    @PostMapping(value =     "/addstudent")
    public String addStudent(@RequestParam String name,
                             @RequestParam String surname,
                             @RequestParam int exam) {
        Student s = new Student();
        s.setName(name);
        s.setSurname(surname);
        s.setExam(exam);
        StudentsBase.addStudent(s);
        return "redirect:/students";
    }
}
