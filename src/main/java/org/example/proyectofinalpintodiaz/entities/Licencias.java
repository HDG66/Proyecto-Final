package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "licencias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class Licencias extends Base{
    @OneToOne
    @JoinColumn(name = "fk_conductor")
    private Conductor conductor;

    public Licencias(long id, Conductor conductor) {
        super(id);
        this.conductor = conductor;
    }

    @Override
    public String toString() {
        return "\nNúmero: " + super.getId();
    }
}
