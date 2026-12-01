package com.coders.mapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coders.mapping.model.Adhar;


@Repository
public interface AdharRepo extends JpaRepository<Adhar, Integer>{

}
