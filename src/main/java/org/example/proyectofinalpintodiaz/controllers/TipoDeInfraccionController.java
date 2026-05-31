package org.example.proyectofinalpintodiaz.controllers;

import org.example.proyectofinalpintodiaz.entities.TipoDeInfraccion;
import org.example.proyectofinalpintodiaz.services.TipoDeInfraccionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/tipoDeInfracciones")
public class TipoDeInfraccionController extends BaseControllerImpl<TipoDeInfraccion, TipoDeInfraccionServiceImpl> {

    public TipoDeInfraccionController () {
    }

    public TipoDeInfraccionController (TipoDeInfraccionServiceImpl service) {
        this.service = service;
    }

    @Autowired
    private TipoDeInfraccionServiceImpl service;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody TipoDeInfraccion tipoDeInfraccion) {

        try {
            return ResponseEntity.ok(service.save(tipoDeInfraccion));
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
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TipoDeInfraccion tipoDeInfraccion){
        try {
            return ResponseEntity.ok(service.update(id, tipoDeInfraccion));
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