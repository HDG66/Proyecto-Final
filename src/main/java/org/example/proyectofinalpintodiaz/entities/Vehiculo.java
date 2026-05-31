package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "vehiculo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class Vehiculo extends Base{
    @Column(name="dominio")
    private String dominio;
    @Column(name="color")
    private String color;
    @Column(name="añoPatentamiento")
    private int añoPatentamiento;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "fk_marca")
    private Marca marca;

    @Override
    public String toString() {
        return "\nNúmero: " + super.getId();
    }

    public String toStringVehi() {
        return "\nNúmero: " + super.getId() + "\nDominio: " + dominio + "\nAño patentamiento: " + añoPatentamiento + "\nColor: " + color + "\nMarca: " + marca;
    }
}
