package org.example.proyectofinalpintodiaz.controllers;

import org.example.proyectofinalpintodiaz.entities.Conductor;
import org.example.proyectofinalpintodiaz.services.ConductorServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/conductores")
public class ConductorController extends BaseControllerImpl<Conductor, ConductorServiceImpl> {

    public ConductorController() {
    }

    public ConductorController(ConductorServiceImpl service) {
        this.service = service;
    }

    @Autowired
    private ConductorServiceImpl service;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Conductor conductor) {
        try {
            return ResponseEntity.ok(service.save(conductor));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        try {
            return ResponseEntity.ok(service.delete(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Conductor conductor){
        try {
            return ResponseEntity.ok(service.update(id, conductor));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id){
        try {
            return ResponseEntity.ok(service.findById(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("")
    public ResponseEntity<?> getAll(){
        try {
            return ResponseEntity.ok(service.findAll());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}