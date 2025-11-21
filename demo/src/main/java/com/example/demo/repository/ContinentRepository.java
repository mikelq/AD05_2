package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.domain.Continent;

public interface ContinentRepository extends JpaRepository<Continent, Integer>{

}
