package com.coders.mapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coders.mapping.model.Person;


@Repository
public interface PersonRepo extends JpaRepository<Person, Integer> {

}
