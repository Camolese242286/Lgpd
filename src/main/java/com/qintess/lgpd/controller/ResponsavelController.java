package com.qintess.lgpd.controller;

import java.util.List; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qintess.lgpd.model.Responsavel;
import com.qintess.lgpd.repository.ResponsavelRepository;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/responsavel")
public class ResponsavelController {
	
    @Autowired
    private ResponsavelRepository responsavelRepository;

    // Endpoint para obter todas as áreas
    @GetMapping
    public List<Responsavel> getResponsavel() {
        return responsavelRepository.findAll();
    }
    
}
