package com.puce.controller;

import com.puce.entity.Libro;
import com.puce.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/libros")
public class LibroController {

    // Inyección de dependencias por campo
    @Autowired
    private LibroService libroService;

    @GetMapping
    public String mostrarLibros(
            @RequestParam(name = "inputLibro", required = false, defaultValue = "") String inputLibro,
            Model model) {

        List<Libro> libros = libroService.buscarLibroTitulo(inputLibro);

        model.addAttribute("inputLibro", inputLibro);
        model.addAttribute("libros", libros);

        return "pages/libroLista";
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        Libro libro = new Libro();
        model.addAttribute("libro",libro);
        return "pages/libroForm";
    }

    @PostMapping("/registrarLibro")
    public String guardarLibro(Libro libro) {
        libroService.guardarLibro(libro);
        System.out.println("Libro guardado");
        return "redirect:/libros";
    }

    @GetMapping("/actualizarLibro/{id}")
    public String actualizarLibro(@PathVariable Long id, Model model) {
        Optional<Libro> libro = libroService.buscarLibroById(id);
        model.addAttribute("libro", libro);
        return "pages/libroForm";
    }

    @GetMapping("eliminarLibro/{id}")
    public String eliminarLibro(@PathVariable Long id){
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }
}

