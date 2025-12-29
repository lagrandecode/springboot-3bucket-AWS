package com.example.studentimages3bucket.Repository;

import com.example.studentimages3bucket.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {
}


//save(student)
//findById(id)
//findAll()
//deleteById(id)
