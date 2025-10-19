package edu.uea.demo.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Entity
@Data
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private int matricula;


    @ManyToMany
    @JoinTable(
        name = "alunos_disciplinas", 
        joinColumns = @JoinColumn(name = "codigo_aluno"), 
        inverseJoinColumns = @JoinColumn(name = "codigo_disciplina")

    )
    private List<Disciplina> disciplinas;









    
}
