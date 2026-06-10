package com.priyanka.student_management.service;

import java.util.List;

import com.priyanka.student_management.entity.Student;

public interface StudentService {
	
	Student saveStudent(Student employee);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

}
