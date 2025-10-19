package edu.uea.demo.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Disciplina {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int codigo;
    private String nome;
    private LocalDate dataInicil;
    private LocalDate dataFim;


    @ManyToOne
    @JoinColumn(name = "professor_ministrante")
    private Professor professorMinistrante;
    
    // o neme aque tem ser o mesmo que esta sendo relacionado na tabela alunos
    @ManyToMany(mappedBy = "disciplinas") 
    private List<Aluno> alunos;
}
