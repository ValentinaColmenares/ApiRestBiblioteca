package com.evolution.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.evolution.management.entity.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long>{
    
}
