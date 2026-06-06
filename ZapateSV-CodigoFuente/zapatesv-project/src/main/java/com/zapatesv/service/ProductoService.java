package com.zapatesv.service;
import com.zapatesv.model.Producto;
import com.zapatesv.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {
    @Autowired private ProductoRepository repo;
    public List<Producto> listarTodos() { return repo.findAll(); }
    public List<Producto> listarDisponibles() { return repo.findByDisponibleTrue(); }
    public List<Producto> listarPorMarca(Long mId) { return repo.findByMarca(mId); }
    public List<Producto> listarPorZapateria(Long zId) { return repo.findByZapateria(zId); }
    public List<Producto> listarPorGenero(String g) { return repo.findByGenero(g); }
    public List<Producto> listarOrdenados() { return repo.findAllOrdenadosPorPrecio(); }
    public Optional<Producto> buscarPorId(Long id) { return repo.findById(id); }
    public Producto guardar(Producto p) { return repo.save(p); }
    public void eliminar(Long id) { repo.deleteById(id); }
}
