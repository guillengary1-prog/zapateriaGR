package com.zapatesv.config;
import com.zapatesv.model.*;
import com.zapatesv.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired private ZapateriaRepository zapRepo;
    @Autowired private MarcaRepository marcaRepo;
    @Autowired private ProductoRepository prodRepo;

    @Override
    public void run(String... args) {
        if (marcaRepo.count() == 0) {
            Marca nike = marcaRepo.save(new Marca("Nike", "Estados Unidos", "Deportiva"));
            Marca adidas = marcaRepo.save(new Marca("Adidas", "Alemania", "Deportiva"));
            Marca converse = marcaRepo.save(new Marca("Converse", "Estados Unidos", "Casual"));
            Marca vans = marcaRepo.save(new Marca("Vans", "Estados Unidos", "Casual"));
            Marca caterpillar = marcaRepo.save(new Marca("CAT", "Estados Unidos", "Trabajo"));

            Zapateria z1 = new Zapateria("MD El Salvador", "Metrocentro, San Salvador", "Mixta");
            z1.setDepartamento("San Salvador"); z1.setMunicipio("San Salvador"); z1.setHorario("9:00 - 20:00"); z1 = zapRepo.save(z1);

            Zapateria z2 = new Zapateria("Hush Puppies Galerias", "Galerias Escalon", "Formal");
            z2.setDepartamento("San Salvador"); z2.setMunicipio("San Salvador"); z2.setHorario("10:00 - 20:00"); z2 = zapRepo.save(z2);

            Zapateria z3 = new Zapateria("Payless Santa Tecla", "Plaza Merliot, Santa Tecla", "Mixta");
            z3.setDepartamento("La Libertad"); z3.setMunicipio("Santa Tecla"); z3.setHorario("9:00 - 19:00"); z3 = zapRepo.save(z3);

            Zapateria z4 = new Zapateria("Sport Line Soyapango", "Centro Comercial Unicentro", "Deportiva");
            z4.setDepartamento("San Salvador"); z4.setMunicipio("Soyapango"); z4.setHorario("9:00 - 19:00"); z4 = zapRepo.save(z4);

            Zapateria z5 = new Zapateria("Calzado Leon Mejicanos", "Calle Principal, Mejicanos", "Casual");
            z5.setDepartamento("San Salvador"); z5.setMunicipio("Mejicanos"); z5.setHorario("8:00 - 18:00"); z5 = zapRepo.save(z5);

            prodRepo.save(new Producto(z1, nike, "Air Max 90", "Hombre", "38-44", new BigDecimal("89.99")));
            prodRepo.save(new Producto(z1, adidas, "Superstar", "Unisex", "36-44", new BigDecimal("79.99")));
            prodRepo.save(new Producto(z1, converse, "Chuck Taylor All Star", "Unisex", "36-42", new BigDecimal("54.99")));
            prodRepo.save(new Producto(z2, nike, "Revolution 6", "Mujer", "35-40", new BigDecimal("64.99")));
            prodRepo.save(new Producto(z2, vans, "Old Skool", "Unisex", "36-43", new BigDecimal("59.99")));
            prodRepo.save(new Producto(z3, adidas, "RunFalcon 3.0", "Hombre", "39-44", new BigDecimal("49.99")));
            prodRepo.save(new Producto(z3, converse, "One Star", "Mujer", "35-40", new BigDecimal("69.99")));
            prodRepo.save(new Producto(z3, caterpillar, "Colorado Boot", "Hombre", "39-45", new BigDecimal("94.99")));
            prodRepo.save(new Producto(z4, nike, "Air Force 1", "Unisex", "36-44", new BigDecimal("99.99")));
            prodRepo.save(new Producto(z4, adidas, "Samba OG", "Hombre", "38-44", new BigDecimal("84.99")));
            prodRepo.save(new Producto(z5, vans, "Slip-On Classic", "Unisex", "36-42", new BigDecimal("44.99")));
            prodRepo.save(new Producto(z5, converse, "Run Star Hike", "Mujer", "35-40", new BigDecimal("74.99")));

            System.out.println(">>> Datos de prueba ZapateSV cargados <<<");
        }
    }
}
