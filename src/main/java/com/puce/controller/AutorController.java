package com.puce.controller;

import com.puce.entity.Autor;
import com.puce.service.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @GetMapping
    public String mostrarAutores(
            @RequestParam(name = "inputAutor", required = false, defaultValue = "") String inputAutor,
            Model model) {

        List<Autor> autores = autorService.buscarAutorNombre(inputAutor);

        model.addAttribute("inputAutor", inputAutor);
        model.addAttribute("autores", autores);

        return "pages/autorLista";
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        Autor autor = new Autor();
        model.addAttribute("autor", autor);
        return "pages/autorForm";
    }

    @PostMapping("/registrarAutor")
    public String guardarAutor(Autor autor, Model model) {
        String nombre = (autor.getNombre() != null) ? autor.getNombre().trim() : null;

        boolean nombreValido = nombre != null
                && nombre.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ\\s.'-]{2,100}$");

        if (!nombreValido) {
            model.addAttribute("autor", autor);
            model.addAttribute("errorValidacion", "Revisa el nombre del autor (entre 2 y 100 caracteres válidos).");
            return "pages/autorForm";
        }

        autor.setNombre(nombre);
        autorService.guardarAutor(autor);
        return "redirect:/autores";
    }

    @GetMapping("/actualizarAutor/{id}")
    public String actualizarAutor(@PathVariable Long id, Model model) {
        Optional<Autor> autorOpt = autorService.buscarAutorById(id);
        Autor autor = autorOpt.orElse(new Autor());
        model.addAttribute("autor", autor);
        return "pages/autorForm";
    }

    @GetMapping("/eliminarAutor/{id}")
    public String eliminarAutor(@PathVariable Long id) {
        autorService.eliminarAutor(id);
        return "redirect:/autores";
    }
}