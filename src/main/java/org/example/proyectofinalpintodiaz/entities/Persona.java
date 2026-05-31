package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@MappedSuperclass
public class Persona extends Base implements Serializable{
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellido")
    private String apellido;



    @Override
    public String toString() {
        return "\nNombre: " + nombre + "\nApellido: " + apellido;
    }
}