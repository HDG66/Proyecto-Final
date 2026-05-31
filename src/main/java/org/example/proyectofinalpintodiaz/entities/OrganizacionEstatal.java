package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "organizacionEstatal")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class OrganizacionEstatal extends Base{
    @Column(name="nombreOrganizacion")
    private String nombreOrganizacion;
    @Column(name="localidad")
    private String localidad;

    @Override
    public String toString() {
        return "\nNúmero: " + super.getId();
    }

    public String toStringOrg() {
        return "\nNúmero: " + super.getId() + "\nNombre: " + nombreOrganizacion + "\nLocalidad: " + localidad;
    }
}
