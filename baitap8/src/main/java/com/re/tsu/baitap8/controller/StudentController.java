package com.re.tsu.baitap8.controller;

import com.re.tsu.baitap8.exception.StudentNotFoundException;
import com.re.tsu.baitap8.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
  private List<Student> students = new ArrayList<Student>();

  public StudentController() {
      students.add(new Student("SV001" , "Nguyen Van A"));
      students.add(new Student("SV002" , "Nguyen Van B"));
  }
  @GetMapping("/{id}")
    public Student getStudentById(@PathVariable String id) {
      for (Student s : students) {
          if (s.getId().equals(id)) {
              return s;
          }
      }
      throw new StudentNotFoundException("Sinh viên với ID " + id + "Không tồn tại") ;
  }



}
