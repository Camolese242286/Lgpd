package com.qintess.lgpd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qintess.lgpd.model.Area;
import com.qintess.lgpd.model.Processos;
import com.qintess.lgpd.repository.AreaRepository;
import com.qintess.lgpd.repository.ProcessosRepository;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping(value = "api/processo")
public class ProcessoController {
	
	 @Autowired
	    private ProcessosRepository repository;

	    // Endpoint para obter todas as áreas
	    @GetMapping
	    public List<Processos> get() {
	        return repository.findAll();
	    }

	    // Endpoint para adicionar uma nova área
	    /*@PostMapping
	    @ResponseStatus(HttpStatus.CREATED)
	    public Area createArea(@RequestBody Area area) {
	        return areaRepository.save(area);    	
	    }*/
	    
	    @PostMapping
	    public ResponseEntity<Processos> criar(@RequestBody Processos processo) {
	        try {
	            Processos novoProcesso = repository.save(processo);
	            return ResponseEntity.ok(novoProcesso);
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	        }
	    }
	    
	    @DeleteMapping("/{id}") // Mapeia DELETE para /api/areas/{id}
	    public ResponseEntity<Void> deletar(@PathVariable Long id) {
	        if (repository.existsById(id)) {
	            repository.deleteById(id);
	            return ResponseEntity.noContent().build(); // 204 No Content
	        } else {
	            return ResponseEntity.notFound().build(); // 404 Not Found
	        }
	    }
	    

}
