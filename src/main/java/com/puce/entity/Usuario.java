package com.puce.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor
@Table(name = "usuarios")
@Data
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(unique = true)
    private String username;

    private String password;

    @OneToOne
    @JoinColumn(name = "tarjetaSuscripcion_id")
    private TarjetaSuscripcion tarjetaSuscripcion;

    @OneToMany(mappedBy = "usuario")
    private List<Prestamo> prestamos;



    /*@ManyToMany
    @JoinTable(name = "prestamos",
            joinColumns = @JoinColumn(name = "id_usuario"),
            inverseJoinColumns = @JoinColumn(name = "id_libro") )
    private List<Libro> libros;*/



}
