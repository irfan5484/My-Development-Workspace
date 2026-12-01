package com.coders.springdatajpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coders.springdatajpa.model.Student;


@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{

}
