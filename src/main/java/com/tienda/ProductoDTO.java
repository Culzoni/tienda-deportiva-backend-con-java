package com.tienda;

public record ProductoDTO(
        String nombre,
        String descripcion,
        double precio,
        String imagen
) {
}
