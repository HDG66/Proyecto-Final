package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "autoridadDeConstatacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class AutoridadDeConstatacion extends Persona {
    @Column(name = "idPlaca")
    private int idPlaca;
    @Column(name = "idLegajo")
    private int idLegajo;

    @Override
    public String toString() {
        return "\nNúmero: " + super.getId();
    }

    public String toStringAut() {
        return "\nNúmero: " + super.getId() + "\nPlaca: " + idPlaca +"\nLegajo: " + idLegajo + "\nNombre: " + super.getNombre() + "\nApellido: " + super.getApellido();
    }
}
