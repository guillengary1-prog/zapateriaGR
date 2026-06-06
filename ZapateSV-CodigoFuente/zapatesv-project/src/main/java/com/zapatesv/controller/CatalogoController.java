package com.zapatesv.controller;
import com.zapatesv.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/catalogo")
public class CatalogoController {
    @Autowired private ProductoService productoService;
    @Autowired private ZapateriaService zapateriaService;
    @Autowired private MarcaService marcaService;

    @GetMapping
    public String catalogo(@RequestParam(required=false) Long marcaId,
                           @RequestParam(required=false) Long zapateriaId,
                           @RequestParam(required=false) String genero, Model model) {
        if (marcaId != null) model.addAttribute("productos", productoService.listarPorMarca(marcaId));
        else if (zapateriaId != null) model.addAttribute("productos", productoService.listarPorZapateria(zapateriaId));
        else if (genero != null && !genero.isEmpty()) model.addAttribute("productos", productoService.listarPorGenero(genero));
        else model.addAttribute("productos", productoService.listarOrdenados());
        model.addAttribute("marcas", marcaService.listarTodas());
        model.addAttribute("zapaterias", zapateriaService.listarActivas());
        model.addAttribute("marcaSel", marcaId);
        model.addAttribute("zapateriaSel", zapateriaId);
        model.addAttribute("generoSel", genero);
        return "catalogo";
    }

    @GetMapping("/zapaterias")
    public String zapaterias(Model model) {
        model.addAttribute("zapaterias", zapateriaService.listarActivas());
        return "zapaterias";
    }
}
