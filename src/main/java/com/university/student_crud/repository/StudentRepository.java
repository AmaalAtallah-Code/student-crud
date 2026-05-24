package com.university.student_crud.repository;

import com.university.student_crud.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// نمرر للـ JpaRepository كلاس الطالب ونوع المعرف الخاص به وهو Long
public interface StudentRepository extends JpaRepository<Student, Long> {
    // جميع عمليات الـ CRUD أصبحت جاهزة تلقائياً هنا مثل: save(), findAll(), findById(), deleteById()
}