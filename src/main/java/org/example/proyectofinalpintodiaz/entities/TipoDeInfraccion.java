package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.util.List;

@Entity
@Table(name = "tipoDeInfraccion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class TipoDeInfraccion extends Base{
    @Column(name="descripInfraccion")
    private String descripInfraccion;
    @Column(name="tipoGravedad")
    private String tipoGravedad;
    @Column(name="importeAsignadoInfraccion")
    private float importeAsignadoInfraccion;
    @Column(name="porcentajeDescuento")
    private float porcentajeDescuento;

    @ManyToOne(optional = false)
    @JoinColumn(name = "fk_infraccion")
    private Infraccion infraccion;

    @Override
    public String toString() {
        return "\nNúmero: " + super.getId();
    }

    public String toStringTipInf() {
        return "\nNúmero: " + super.getId() + "\nImporte asignado: " + importeAsignadoInfraccion + "\nDescripción: " + descripInfraccion + "\nGravedad: " + tipoGravedad + "\nPorcentaje descuento: " + porcentajeDescuento;
    }
}