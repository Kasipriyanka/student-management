package com.priyanka.student_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.priyanka.student_management.entity.Student;
import com.priyanka.student_management.repo.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	@Override
	public Student getStudentById(Long id) {
		return studentRepository.findById(id).orElse(null);
	}

	@Override
	public Student updateStudent(Long id, Student student) {

		Student existingStudent = studentRepository.findById(id).orElse(null);

		if (existingStudent != null) {
			existingStudent.setStudentName(student.getStudentName());
			existingStudent.setEmail(student.getEmail());
			existingStudent.setDepartment(student.getDepartment());
			existingStudent.setGrade(student.getGrade());

			return studentRepository.save(existingStudent);
		}

		return null;
	}

	@Override
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}

}
