package com.mthree.crud_app.service;

import com.mthree.crud_app.entity.Student;
import com.mthree.crud_app.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService (StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public void deleteStudentById(Long id) {
        studentRepository.deleteById(id);
    }

    public Student updateStudent(long id, Student updatedStudent) {
        Student student = studentRepository.findById(id).orElse(null);
        if(student != null){
            student.setName(updatedStudent.getName());
            student.setFees(updatedStudent.getFees());
            student.setSubName(updatedStudent.getSubName());
            return studentRepository.save(student);
        }
        return null;
    }


}
