package org.example.proyectofinalpintodiaz.controllers;

import org.example.proyectofinalpintodiaz.entities.Ruta;
import org.example.proyectofinalpintodiaz.services.RutaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/rutas")
public class RutaController extends BaseControllerImpl<Ruta, RutaServiceImpl> {

    public RutaController () {
    }

    public RutaController (RutaServiceImpl service) {
        this.service = service;
    }

    @Autowired
    private RutaServiceImpl service;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Ruta ruta) {

        try {
            return ResponseEntity.ok(service.save(ruta));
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
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Ruta ruta){
        try {
            return ResponseEntity.ok(service.update(id, ruta));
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