package com.evolution.management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evolution.management.entity.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long>{
    Optional<Autor> findById(Long id);
}
