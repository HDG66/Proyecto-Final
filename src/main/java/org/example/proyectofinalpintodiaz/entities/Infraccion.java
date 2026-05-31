package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "infraccion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class Infraccion extends Base{
    @Column(name="descripInfraccion")
    private String descripInfraccion;
    @Column(name="importeInfraccion")
    private float importeInfraccion;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "infraccion_tipoDeInfraccion",
            joinColumns = @JoinColumn(name = "infraccion_id"),
            inverseJoinColumns = @JoinColumn(name = "tipoDeInfraccion_id")
    )
    private List<TipoDeInfraccion> InfraccionNomenclada = new ArrayList<TipoDeInfraccion>();

    @ManyToOne
    @JoinColumn(name = "fk_actaDeContactacion")
    private ActaDeContactacion actaDeContactacion;

    public Infraccion(String descripInfraccion, float importeInfraccion) {
        this.descripInfraccion = descripInfraccion;
        this.importeInfraccion = importeInfraccion;
    }

    @Override
    public String toString() {
        return "Número: " + super.getId();
    }

    public String toStringInf() {
        return "" + InfraccionNomenclada;
    }
}