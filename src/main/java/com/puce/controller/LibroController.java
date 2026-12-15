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
            model.addAttribute("libro", libro);
            return "pages/libroForm";
        }

        @PostMapping("/registrarLibro")
        public String guardarLibro(Libro libro, Model model) {
            String nombreAutor = (libro.getAutor() != null) ? libro.getAutor().getNombre() : null;
            String isbn = (libro.getIsbn() != null) ? libro.getIsbn().trim() : null;
            String anioTexto = String.valueOf(libro.getAnioPublicacion()).trim();

            boolean autorValido = nombreAutor != null
                    && nombreAutor.trim().matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ\\s.'-]{2,100}$");
            boolean isbnValido = isbn != null
                    && isbn.matches("^(?:\\d{10}|\\d{13})$");
            boolean anioValido = anioTexto.matches("^(1[0-9]{3}|20[0-9]{2})$");

            if (!autorValido || !isbnValido || !anioValido) {
                model.addAttribute("libro", libro);
                model.addAttribute("errorValidacion", "Revisa los campos: Autor, ISBN (10 o 13 dígitos) y Año de publicación.");
                return "pages/libroForm";
            }

            libro.getAutor().setNombre(nombreAutor.trim());
            libro.setIsbn(isbn);

            libroService.guardarLibro(libro);
            System.out.println("Libro guardado");
            return "redirect:/libros";
        }

        @GetMapping("/actualizarLibro/{id}")
        public String actualizarLibro(@PathVariable Long id, Model model) {
            Optional<Libro> libroOpt = libroService.buscarLibroById(id);
            Libro libro = libroOpt.orElse(new Libro());
            model.addAttribute("libro", libro);
            return "pages/libroForm";
        }

        @GetMapping("/eliminarLibro/{id}")
        public String eliminarLibro(@PathVariable Long id) {
            libroService.eliminarLibro(id);
            return "redirect:/libros";
        }
    }