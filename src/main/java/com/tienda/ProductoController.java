package com.tienda;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @GetMapping
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();

        lista.add(new Producto(1L, "Camiseta Titular Argentina", "Indumentaria", 89999.0, 15));
        lista.add(new Producto(2L, "Pelota Profesional Nº 5", "Accesorios", 54500.0, 8));
        lista.add(new Producto(3L, "Zapatillas Running Pro", "Calzado", 135000.0, 5));

        return lista;
    }
}
