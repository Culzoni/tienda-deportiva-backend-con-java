package com.tienda;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            return productoRepository.findByNombreContainingIgnoreCase(nombre);
        }
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Producto crearProducto(ProductoDTO dto) {
        Producto nuevo = new Producto(
                dto.nombre(),
                dto.descripcion(),
                dto.precio(),
                dto.imagen()
        );
        return productoRepository.save(nuevo);
    }

    public Optional<Producto> actualizarProducto(Long id, ProductoDTO dto) {
        return productoRepository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setNombre(dto.nombre());
                    productoExistente.setDescripcion(dto.descripcion());
                    productoExistente.setPrecio(dto.precio());
                    productoExistente.setImagen(dto.imagen());
                    return productoRepository.save(productoExistente);
                });
    }

    public boolean eliminar(Long id)
    {
            if (!productoRepository.existsById(id)) {
                return false;
            }
            productoRepository.deleteById(id);
            return true;
        }
}

