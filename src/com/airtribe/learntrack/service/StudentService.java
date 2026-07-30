package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Overloaded: caller provides an email
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch);
        studentRepository.add(student);
        return student;
    }

    // Overloaded: caller skips the email
    public Student addStudent(String firstName, String lastName, String batch) {
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, batch);
        studentRepository.add(student);
        return student;
    }

    public List<Student> listStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        return studentRepository.findById(id);
    }

    // "Deactivate instead of delete" as the brief requires
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        student.setActive(false);
    }

    public void updateStudentEmail(int id, String newEmail) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        student.setEmail(newEmail);
    }
}
