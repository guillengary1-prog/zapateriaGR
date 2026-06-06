package com.zapatesv.controller;
import com.zapatesv.model.*;
import com.zapatesv.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import javax.validation.Valid;

@Controller @RequestMapping("/admin")
public class AdminController {
    @Autowired private ZapateriaService zapateriaService;
    @Autowired private ProductoService productoService;
    @Autowired private MarcaService marcaService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalZapaterias", zapateriaService.listarTodas().size());
        model.addAttribute("totalProductos", productoService.listarDisponibles().size());
        model.addAttribute("totalMarcas", marcaService.listarTodas().size());
        return "admin/dashboard";
    }

    @GetMapping("/zapaterias") public String listarZap(Model m) { m.addAttribute("zapaterias", zapateriaService.listarTodas()); return "admin/zapaterias"; }
    @GetMapping("/zapaterias/nueva") public String nuevaZap(Model m) { m.addAttribute("zapateria", new Zapateria()); return "admin/zapateria-form"; }
    @PostMapping("/zapaterias/guardar")
    public String guardarZap(@Valid @ModelAttribute Zapateria z, BindingResult r, RedirectAttributes rd) {
        if(r.hasErrors()) return "admin/zapateria-form";
        zapateriaService.guardar(z); rd.addFlashAttribute("mensaje","Zapateria guardada"); return "redirect:/admin/zapaterias";
    }
    @GetMapping("/zapaterias/editar/{id}") public String editarZap(@PathVariable Long id, Model m) { zapateriaService.buscarPorId(id).ifPresent(z->m.addAttribute("zapateria",z)); return "admin/zapateria-form"; }
    @GetMapping("/zapaterias/eliminar/{id}") public String eliminarZap(@PathVariable Long id, RedirectAttributes rd) { zapateriaService.eliminar(id); rd.addFlashAttribute("mensaje","Eliminada"); return "redirect:/admin/zapaterias"; }

    @GetMapping("/productos") public String listarProd(Model m) { m.addAttribute("productos", productoService.listarTodos()); return "admin/productos"; }
    @GetMapping("/productos/nuevo") public String nuevoProd(Model m) { m.addAttribute("producto", new Producto()); m.addAttribute("zapaterias", zapateriaService.listarActivas()); m.addAttribute("marcas", marcaService.listarTodas()); return "admin/producto-form"; }
    @PostMapping("/productos/guardar")
    public String guardarProd(@Valid @ModelAttribute Producto p, BindingResult r, Model m, RedirectAttributes rd) {
        if(r.hasErrors()){m.addAttribute("zapaterias",zapateriaService.listarActivas());m.addAttribute("marcas",marcaService.listarTodas());return "admin/producto-form";}
        productoService.guardar(p); rd.addFlashAttribute("mensaje","Producto guardado"); return "redirect:/admin/productos";
    }
    @GetMapping("/productos/eliminar/{id}") public String eliminarProd(@PathVariable Long id, RedirectAttributes rd) { productoService.eliminar(id); rd.addFlashAttribute("mensaje","Eliminado"); return "redirect:/admin/productos"; }
}
