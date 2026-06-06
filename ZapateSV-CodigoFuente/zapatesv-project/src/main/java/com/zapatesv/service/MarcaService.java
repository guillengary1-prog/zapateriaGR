package com.zapatesv.service;
import com.zapatesv.model.Marca;
import com.zapatesv.repository.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarcaService {
    @Autowired private MarcaRepository repo;
    public List<Marca> listarTodas() { return repo.findAll(); }
    public Marca guardar(Marca m) { return repo.save(m); }
    public void eliminar(Long id) { repo.deleteById(id); }
}
