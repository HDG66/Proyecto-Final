package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "marca")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class Marca extends Base{
    @Column(name="marcaAuto")
    private String marcaAuto;

    @Override
    public String toString() {
        return marcaAuto;
    }
}