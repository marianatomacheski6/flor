package com.tulipa.flor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tulipa.flor.modelo.Materia;


public interface MateriaRepository extends JpaRepository  <Materia, Long> {
    
    @Query ( value = "select * from materia where nome like ?", nativeQuery =   true )
    public Materia findByNome(String nome);

}
