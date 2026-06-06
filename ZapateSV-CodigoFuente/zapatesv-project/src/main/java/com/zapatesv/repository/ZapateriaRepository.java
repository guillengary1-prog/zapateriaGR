package com.zapatesv.repository;
import com.zapatesv.model.Zapateria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ZapateriaRepository extends JpaRepository<Zapateria, Long> {
    List<Zapateria> findByActivaTrue();
    List<Zapateria> findByTipo(String tipo);
    List<Zapateria> findByDepartamento(String departamento);
}
