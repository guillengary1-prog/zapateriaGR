package com.zapatesv.controller;
import com.zapatesv.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @Autowired private ProductoService productoService;
    @Autowired private ZapateriaService zapateriaService;
    @Autowired private MarcaService marcaService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("productos", productoService.listarDisponibles());
        model.addAttribute("zapaterias", zapateriaService.listarActivas());
        model.addAttribute("marcas", marcaService.listarTodas());
        return "index";
    }
    @GetMapping("/about") public String about() { return "about"; }
}
