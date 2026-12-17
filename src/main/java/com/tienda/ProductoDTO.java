package com.tienda;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ProductoDTO(
        @NotBlank(message = "El nombre del producto es obligatorio") 
        String nombre,        
        String descripcion,
        @Positive(message = "El precio debe ser mayor a cero") 
        double precio,
        String imagen
) {
}
