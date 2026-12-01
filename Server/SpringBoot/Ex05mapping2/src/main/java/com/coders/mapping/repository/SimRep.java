package com.coders.mapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coders.mapping.model.Sim;




@Repository
public interface SimRep extends JpaRepository<Sim, Integer>{

}
