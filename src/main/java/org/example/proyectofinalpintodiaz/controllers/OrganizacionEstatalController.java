package org.example.proyectofinalpintodiaz.controllers;

import org.example.proyectofinalpintodiaz.entities.OrganizacionEstatal;
import org.example.proyectofinalpintodiaz.services.OrganizacionEstatalServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/organizacionesEstatales")
public class OrganizacionEstatalController extends BaseControllerImpl<OrganizacionEstatal, OrganizacionEstatalServiceImpl> {

    public OrganizacionEstatalController () {
    }

    public OrganizacionEstatalController (OrganizacionEstatalServiceImpl service) {
        this.service = service;
    }

    @Autowired
    private OrganizacionEstatalServiceImpl service;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody OrganizacionEstatal organizacionEstatal) {

        try {
            return ResponseEntity.ok(service.save(organizacionEstatal));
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
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody OrganizacionEstatal organizacionEstatal){
        try {
            return ResponseEntity.ok(service.update(id, organizacionEstatal));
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