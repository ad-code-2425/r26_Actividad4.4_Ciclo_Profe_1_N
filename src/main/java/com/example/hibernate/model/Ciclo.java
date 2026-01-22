package com.example.hibernate.model;

import static jakarta.persistence.GenerationType.IDENTITY;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "cicloformativo")
public class Ciclo implements java.io.Serializable {

    private Integer idCiclo;
    private String nombre;
    private Integer horas;
    private Set<Profesor> profesores = new HashSet<Profesor>(0);

    public Ciclo() {
    }

    public Ciclo(String nombreCiclo, Integer horas) {
        this.nombre = nombreCiclo;
        this.horas = horas;
    }

    @Id
    @GeneratedValue(strategy = IDENTITY)

    @Column(name = "idCiclo", unique = true, nullable = false)
    public Integer getIdCiclo() {
        return this.idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    @Column(name = "nombreCiclo", length = 100)
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombreCiclo) {
        this.nombre = nombreCiclo;
    }

    @Column(name = "horas")
    public Integer getHoras() {
        return this.horas;
    }

    public void setHoras(Integer horas) {
        this.horas = horas;
    }

    @Override
    public String toString() {
        return "CicloFormativo [idCiclo=" + idCiclo + ", nombreCiclo=" + nombre + ", horas=" + horas + "]";
    }

    @OneToMany(mappedBy = "ciclo")
    public Set<Profesor> getProfesores() {
        return profesores;
    }

    public void setProfesores(Set<Profesor> profesores) {
        this.profesores = profesores;
    }

}
