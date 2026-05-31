package org.example.proyectofinalpintodiaz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "actadecontactacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Audited
public class ActaDeContactacion extends Base{
    @OneToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "actaDeContactacion_infraccion",
            joinColumns = @JoinColumn(name = "actaDeContactacion_id"),
            inverseJoinColumns = @JoinColumn(name = "infraccion_id")
    )
    private List<Infraccion> infracciones = new ArrayList<Infraccion>();

    @Column(name = "fechaDeLabrado")
    private Date fechaDeLabrado;
    @Column(name = "fechaVtoPagoVolun")
    private Date fechaVtoPagoVolun;
    @Column(name = "horaDeLabrado")
    private LocalTime horaDeLabrado;
    @Column(name = "lugarDeConstatacion")
    private String lugarDeConstatacion;
    @Column(name = "observaciones")
    private String observaciones;

    @OneToOne
    @JoinColumn(name = "fk_ruta")
    private Ruta ruta;

    @OneToOne
    @JoinColumn(name = "fk_organizacionEstatal")
    private OrganizacionEstatal organizacionEstatal;

    @OneToOne
    @JoinColumn(name = "fk_vehiculo")
    private Vehiculo vehiculo;

    @OneToOne
    @JoinColumn(name = "fk_autoridadDeConstatacion")
    private AutoridadDeConstatacion autoridadDeConstatacion;

    @OneToOne
    @JoinColumn(name = "fk_licencias")
    private Licencias licencias;

    @Override
    public String toString() {
        return  "\nNúmero: " + super.getId() +
                "\nFecha de labrado: " + fechaDeLabrado +
                "\nFecha venta de pago voluntario: " + fechaVtoPagoVolun +
                "\nHora de labrado: " + horaDeLabrado +
                "\nLugar de Constatación: " + lugarDeConstatacion +
                "\nObservaciones: " + observaciones +
                "\nInfracciones: " + infracciones.toString() +
                "\nRuta: " + ruta.toStringRut() +
                "\nOrganización Estatal: " + organizacionEstatal.toStringOrg() +
                "\nVehículo: " + vehiculo.toStringVehi() +
                "\nAutoridad de Constatación: " + autoridadDeConstatacion.toStringAut() +
                "\nLicencias: " + licencias.toString();
    }
}