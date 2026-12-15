package com.tienda;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping
    public List<Producto> listarProductos(@RequestParam(required = false) String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            return productoRepository.findByNombreContainingIgnoreCase(nombre);
        }
        return productoRepository.findAll();
    }

    // 2. Obtener un producto puntual por ID
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Crear un nuevo producto usando DTO
    @PostMapping
    public Producto crearProducto(@RequestBody ProductoDTO dto) {
        Producto nuevo = new Producto(
                dto.nombre(),
                dto.descripcion(),
                dto.precio(),
                dto.imagen()
        );
        return productoRepository.save(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody ProductoDTO dto) {
        return productoRepository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setNombre(dto.nombre());
                    productoExistente.setDescripcion(dto.descripcion());
                    productoExistente.setPrecio(dto.precio());
                    productoExistente.setImagen(dto.imagen());
                    Producto guardado = productoRepository.save(productoExistente);
                    return ResponseEntity.ok(guardado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Eliminar un producto por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
