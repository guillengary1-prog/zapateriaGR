package com.zapatesv.model;
import javax.persistence.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "productos")
public class Producto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "zapateria_id", nullable = false)
    private Zapateria zapateria;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    @NotBlank private String modelo;
    private String genero; // Hombre, Mujer, Unisex, Nino
    private String tallas; // "36-42", "38-44"

    @NotNull @Positive
    @Column(precision = 8, scale = 2)
    private BigDecimal precio;

    private Boolean disponible = true;
    private String imagenUrl;

    public Producto() {}
    public Producto(Zapateria z, Marca m, String modelo, String genero, String tallas, BigDecimal precio) {
        this.zapateria = z; this.marca = m; this.modelo = modelo;
        this.genero = genero; this.tallas = tallas; this.precio = precio; this.disponible = true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Zapateria getZapateria() { return zapateria; }
    public void setZapateria(Zapateria z) { this.zapateria = z; }
    public Marca getMarca() { return marca; }
    public void setMarca(Marca m) { this.marca = m; }
    public String getModelo() { return modelo; }
    public void setModelo(String mo) { this.modelo = mo; }
    public String getGenero() { return genero; }
    public void setGenero(String g) { this.genero = g; }
    public String getTallas() { return tallas; }
    public void setTallas(String t) { this.tallas = t; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal p) { this.precio = p; }
    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean d) { this.disponible = d; }
    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String i) { this.imagenUrl = i; }
}
