package org.example.proyectofinalpintodiaz.controllers;

import org.example.proyectofinalpintodiaz.entities.AutoridadDeConstatacion;
import org.example.proyectofinalpintodiaz.services.AutoridadDeConstatacionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/autoridadesDeConstatacion")
public class AutoridadDeConstatacionController extends BaseControllerImpl<AutoridadDeConstatacion, AutoridadDeConstatacionServiceImpl> {

    public AutoridadDeConstatacionController () {
    }

    public AutoridadDeConstatacionController (AutoridadDeConstatacionServiceImpl service) {
        this.service = service;
    }

    @Autowired
    private AutoridadDeConstatacionServiceImpl service;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody AutoridadDeConstatacion autoridadDeConstatacion) {
        try {
            return ResponseEntity.ok(service.save(autoridadDeConstatacion));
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
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody AutoridadDeConstatacion autoridadDeConstatacion){
        try {
            return ResponseEntity.ok(service.update(id, autoridadDeConstatacion));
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