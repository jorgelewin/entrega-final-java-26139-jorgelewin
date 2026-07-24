package com.techlab.pos.producto.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "El nombre del producto no puede estar vacío")
    @Size(max = 100, message = "El nombre del producto no puede tener más de 100 caracteres")
    @Column(nullable = false, unique = true, length = 100, columnDefinition = "VARCHAR(100)")
    private String nombre;
    @Size(max = 255, message = "La descripción del producto no puede tener más de 255 caracteres")
    @Column(nullable = true, length = 255)
    private String descripcion;
    @NotNull(message = "El precio del producto no puede ser nulo")
    @Positive(message = "El precio del producto debe ser un valor positivo")
    @Column(precision = 10, scale = 2)
    private BigDecimal precio;
    @Pattern(regexp = "(?i)^(https?://[^\\s]+\\.(?:jpg|jpeg|png|gif))(?:[?#].*)?$",
            message = "La URL de la imagen debe ser una URL http(s) válida que termine en .jpg, .jpeg, .png o .gif")
    @Size(max = 255, message = "La URL de la imagen no puede tener más de 255 caracteres")
    @JsonProperty("url_imagen")
    @Column(nullable = true, length = 255)
    private String urlImagen;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
