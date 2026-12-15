package com.puce.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    private String isbn;

    private int anioPublicacion;

    private String editorial;


    private int numeroPaginas;

    @ManyToOne
    @JoinColumn(name = "id_autor")
    private Autor autor;

    @ManyToOne
    @JoinColumn(name = "id_genero")
    private Genero genero;

    @OneToMany(mappedBy = "libro")
    private List<Prestamo> prestamos;

    /*@ManyToMany(mappedBy = "libros")
    private List<Usuario> usuarios;*/


}