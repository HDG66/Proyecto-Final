package org.example.proyectofinalpintodiaz.controllers;

import org.example.proyectofinalpintodiaz.entities.ActaDeContactacion;
import org.example.proyectofinalpintodiaz.services.ActaDeContactacionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/actasDeContactacion")
public class ActaDeContactacionController extends BaseControllerImpl<ActaDeContactacion, ActaDeContactacionServiceImpl> {

    public ActaDeContactacionController () {
    }

    public ActaDeContactacionController (ActaDeContactacionServiceImpl service) {
        this.service = service;
    }

    @Autowired
    private ActaDeContactacionServiceImpl service;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody ActaDeContactacion actaDeContactacion) {
        try {
            return ResponseEntity.ok(service.save(actaDeContactacion));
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
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ActaDeContactacion actaDeContactacion){
        try {
            return ResponseEntity.ok(service.update(id, actaDeContactacion));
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