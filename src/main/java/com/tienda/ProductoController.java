package com.tienda;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173") // Asegurate de que coincida con el puerto de tu React
public class ProductoController {

    private final ProductoRepository productoRepository;

    // Inyección de dependencias por constructor
    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll(); // Ahora lee directo de PostgreSQL
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto); // Ahora guarda directo en PostgreSQL
    }
}
