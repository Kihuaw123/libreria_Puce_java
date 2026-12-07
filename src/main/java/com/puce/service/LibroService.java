
package com.puce.service;

import com.puce.entity.Libro;
import com.puce.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    // Guardar libro
    public Libro guardarLibro(Libro libro) {
        libroRepository.save(libro);
        return libro;
    }

    // Buscar libros por título
    public List<Libro> buscarLibroTitulo(String inputLibro) {
        return libroRepository.findByTituloContainingIgnoreCase(inputLibro);
    }

    public Optional<Libro> buscarLibroById(Long id) {
        return libroRepository.findById(id);
    }

    // Eliminar libro por ID
    public void eliminarLibro(Long id) {
        libroRepository.deleteById(id);
    }


}

