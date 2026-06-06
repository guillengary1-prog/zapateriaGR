package com.zapatesv.repository;
import com.zapatesv.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByDisponibleTrue();
    @Query("SELECT p FROM Producto p WHERE p.disponible=true AND p.marca.id=:mId")
    List<Producto> findByMarca(@Param("mId") Long mId);
    @Query("SELECT p FROM Producto p WHERE p.disponible=true AND p.zapateria.id=:zId")
    List<Producto> findByZapateria(@Param("zId") Long zId);
    @Query("SELECT p FROM Producto p WHERE p.disponible=true AND p.genero=:g")
    List<Producto> findByGenero(@Param("g") String g);
    @Query("SELECT p FROM Producto p WHERE p.disponible=true ORDER BY p.precio ASC")
    List<Producto> findAllOrdenadosPorPrecio();
}
