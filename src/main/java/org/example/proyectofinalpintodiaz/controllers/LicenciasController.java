package org.example.proyectofinalpintodiaz.controllers;

import org.example.proyectofinalpintodiaz.entities.Licencias;
import org.example.proyectofinalpintodiaz.services.LicenciasServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/licencias")
public class LicenciasController extends BaseControllerImpl<Licencias, LicenciasServiceImpl> {

    public LicenciasController() {
    }

    public LicenciasController (LicenciasServiceImpl  service) {
        this.service = service;
    }


    @Autowired
    private LicenciasServiceImpl service;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody Licencias licencias) {

        try {
            return ResponseEntity.ok(service.save(licencias));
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
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Licencias licencias){
        try {
            return ResponseEntity.ok(service.update(id, licencias));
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