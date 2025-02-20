package com.qintess.lgpd.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;   
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "responsavel")
@Data
public class Responsavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    
    public Responsavel(@JsonProperty("nome") String nome) {
        this.nome = nome;
    }

    public Responsavel() {}
}