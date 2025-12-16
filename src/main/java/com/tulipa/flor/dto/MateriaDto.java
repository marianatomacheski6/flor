package com.tulipa.flor.dto;

import com.tulipa.flor.modelo.Materia;
import com.tulipa.flor.modelo.Professor;

public class MateriaDto {

    private String nome;
    private ProfessorDto professorDto;
    
    @Deprecated
    public MateriaDto() {
    }


    public MateriaDto(String nome) {
        this.nome = nome;
    }


    public MateriaDto(String nome, ProfessorDto professorDto) {
        this.nome = nome;
        this.professorDto = professorDto;
    }

    
    public String getNome() {
        return nome;
    }
    
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public ProfessorDto getProfessorDto() {
        return professorDto;
    }
    
    
    public void setProfessorDto(ProfessorDto professorDto) {
        this.professorDto = professorDto;
    }


    public Materia novaMateria(){
        return new Materia(this.nome);
    }   


    @Override
    public String toString() {
        return "MateriaDto [nome=" + nome + "]";
    }


}
