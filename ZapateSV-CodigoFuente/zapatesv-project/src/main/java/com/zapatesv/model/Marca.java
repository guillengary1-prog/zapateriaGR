package com.zapatesv.model;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;

@Entity
@Table(name = "marcas")
public class Marca {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Column(nullable = false, unique = true)
    private String nombre;
    private String paisOrigen;
    private String categoria; // Deportiva, Casual, Formal, Lujo

    public Marca() {}
    public Marca(String nombre, String pais, String cat) {
        this.nombre = nombre; this.paisOrigen = pais; this.categoria = cat;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String n) { this.nombre = n; }
    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String p) { this.paisOrigen = p; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String c) { this.categoria = c; }
}
