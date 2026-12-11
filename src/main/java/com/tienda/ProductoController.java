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

        lista.add(new Producto(1L, "Zapatillas Running", "Zapatillas para correr", 85000.0, "/vite.svg"));
        lista.add(new Producto(2L, "Remera Deportiva", "Remera de tela transpirable para mantenerte fresco durante el entrenamiento", 25000.0, "/vite.svg"));
        lista.add(new Producto(3L, "Pantalon Deportivo", "Pantalon comodo con bolsillos con cierre y ajuste elastico en la cintura", 40000.0, "/vite.svg"));

        return lista;
    }
}
