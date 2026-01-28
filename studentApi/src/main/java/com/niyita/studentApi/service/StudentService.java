package com.niyita.studentApi.service;

import com.niyita.studentApi.entity.Student;
import com.niyita.studentApi.repository.StudentRepository;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    public List<Student> getAll(){
        return studentRepository.findAll();
    }
    public Student getById(Long id){
        return studentRepository.findById(id).orElse(null);
    }
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }
    public void deleteStudent(Long id){
         studentRepository.deleteById(id);
    }

}
