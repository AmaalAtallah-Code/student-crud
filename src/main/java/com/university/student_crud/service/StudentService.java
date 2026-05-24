package com.university.student_crud.service;

import com.university.student_crud.model.Student;
import com.university.student_crud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // 1. جلب كل الطلاب (Read)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 2. جلب طالب واحد بواسطة الـ ID (Read)
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // 3. إضافة طالب جديد أو تحديث طالب حالي (Create / Update)
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // 4. حذف طالب بواسطة الـ ID (Delete)
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
