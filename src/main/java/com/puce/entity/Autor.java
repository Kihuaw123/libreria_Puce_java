package com.puce.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String nacionalidad;
    private String isbn;
    private Integer edad;
    private String generoConocido;
    private String fechaNacimiento;

    @OneToMany(mappedBy = "autor")
    private List<Libro> libros = new ArrayList<>();
}