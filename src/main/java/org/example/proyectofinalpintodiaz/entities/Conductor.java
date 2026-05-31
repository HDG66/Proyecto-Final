package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "conductor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class Conductor extends Persona {
    @Column(name="domicilio")
    private String domicilio;

    @Override
    public String toString() {
        return "\nNúmero: " + super.getId();
    }

    public String toStringCon() {
        return "\nNúmero: " + super.getId() + "\nDomicilio: " + domicilio + "\nNombre: " + super.getNombre() + "\nApellido: " + super.getApellido();
    }
}
