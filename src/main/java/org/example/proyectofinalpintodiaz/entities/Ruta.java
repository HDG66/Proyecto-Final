package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "ruta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class Ruta extends Base{
    @Column(name="nombreRuta")
    private String nombreRuta;
    @Column(name="kmRuta")
    private String kmRuta;

    @Override
    public String toString() {
        return "\nNúmero: " + super.getId();
    }

    public String toStringRut() {
        return "\nNúmero: " + super.getId() + "\nNombre: " + nombreRuta + "\nKm: " + kmRuta;
    }
}