package com.saniyeyakut.springbootapi.repository;
import com.saniyeyakut.springbootapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
