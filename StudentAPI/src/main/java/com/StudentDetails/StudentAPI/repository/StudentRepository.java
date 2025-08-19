package com.StudentDetails.StudentAPI.repository;

import com.StudentDetails.StudentAPI.Entity.Student;
import com.StudentDetails.StudentAPI.dto.MyStudent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
