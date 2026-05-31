package org.example.proyectofinalpintodiaz.entities.audit;

import jakarta.persistence.*;
import lombok.Data;
import org.example.proyectofinalpintodiaz.config.CustomRevisionListener;
import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;
import java.time.LocalDateTime;

import java.io.Serializable;

@Entity
@Table(name = "REVISION_INFO")
@RevisionEntity(CustomRevisionListener.class)
@Data
public class Revision implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @RevisionNumber
    private int id;

    @Column(name = "REVISION_DATE")
    @RevisionTimestamp
    private LocalDateTime date;
}