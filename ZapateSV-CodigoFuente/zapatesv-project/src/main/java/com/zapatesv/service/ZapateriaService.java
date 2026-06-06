package com.zapatesv.service;
import com.zapatesv.model.Zapateria;
import com.zapatesv.repository.ZapateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ZapateriaService {
    @Autowired private ZapateriaRepository repo;
    public List<Zapateria> listarTodas() { return repo.findAll(); }
    public List<Zapateria> listarActivas() { return repo.findByActivaTrue(); }
    public Optional<Zapateria> buscarPorId(Long id) { return repo.findById(id); }
    public Zapateria guardar(Zapateria z) { return repo.save(z); }
    public void eliminar(Long id) { repo.deleteById(id); }
}
