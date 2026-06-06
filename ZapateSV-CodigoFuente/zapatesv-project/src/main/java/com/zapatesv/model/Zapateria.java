package com.zapatesv.model;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "zapaterias")
public class Zapateria {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "La direccion es obligatoria")
    @Column(nullable = false)
    private String direccion;

    private String departamento;
    private String municipio;
    private String telefono;
    private String tipo; // Deportiva, Casual, Formal, Infantil, Mixta
    private String horario;
    private String imagenUrl;
    private Boolean activa = true;

    @OneToMany(mappedBy = "zapateria", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Producto> productos;

    public Zapateria() {}
    public Zapateria(String nombre, String direccion, String tipo) {
        this.nombre = nombre; this.direccion = direccion; this.tipo = tipo; this.activa = true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String d) { this.departamento = d; }
    public String getMunicipio() { return municipio; }
    public void setMunicipio(String m) { this.municipio = m; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String t) { this.telefono = t; }
    public String getTipo() { return tipo; }
    public void setTipo(String t) { this.tipo = t; }
    public String getHorario() { return horario; }
    public void setHorario(String h) { this.horario = h; }
    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String i) { this.imagenUrl = i; }
    public Boolean getActiva() { return activa; }
    public void setActiva(Boolean a) { this.activa = a; }
    public List<Producto> getProductos() { return productos; }
    public void setProductos(List<Producto> p) { this.productos = p; }
}
