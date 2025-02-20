package com.qintess.lgpd.controller;

import java.util.List;     

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.qintess.lgpd.model.Area;
import com.qintess.lgpd.repository.AreaRepository;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/area")
public class AreaController {
	
    @Autowired
    private AreaRepository areaRepository;

    // Endpoint para obter todas as áreas
    @GetMapping
    public List<Area> getAreas() {
        return areaRepository.findAll();
    }

    // Endpoint para adicionar uma nova área
    /*@PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Area createArea(@RequestBody Area area) {
        return areaRepository.save(area);    	
    }*/
    
    @PostMapping
    public ResponseEntity<Area> criarArea(@RequestBody Area area) {
        try {
            Area novaArea = areaRepository.save(area);
            return ResponseEntity.ok(novaArea);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @DeleteMapping("/{id}") // Mapeia DELETE para /api/areas/{id}
    public ResponseEntity<Void> deletarArea(@PathVariable Long id) {
        if (areaRepository.existsById(id)) {
            areaRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
    
}
