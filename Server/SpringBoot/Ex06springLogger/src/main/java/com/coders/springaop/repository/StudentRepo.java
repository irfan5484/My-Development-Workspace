package com.coders.springaop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coders.springaop.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{

}
