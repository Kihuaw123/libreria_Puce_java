package com.puce.service;

import com.puce.entity.Autor;
import com.puce.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    // Guardar autor
    public Autor guardarAutor(Autor autor) {
        return autorRepository.save(autor);
    }

    // Buscar autores por nombre
    public List<Autor> buscarAutorNombre(String inputAutor) {
        if (inputAutor == null || inputAutor.isBlank()) {
            return autorRepository.findAll();
        }
        return autorRepository.findByNombreContainingIgnoreCase(inputAutor.trim());
    }

    // Buscar autor por ID
    public Optional<Autor> buscarAutorById(Long id) {
        return autorRepository.findById(id);
    }

    // Eliminar autor por ID
    public void eliminarAutor(Long id) {
        autorRepository.deleteById(id);
    }
}