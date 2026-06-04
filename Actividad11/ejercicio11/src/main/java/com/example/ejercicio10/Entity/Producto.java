package com.example.ejercicio10.Entity; // Define el paquete de la entidad

import jakarta.persistence.Column; // Permite configurar columnas
import jakarta.persistence.Entity; // Marca una clase como entidad JPA
import jakarta.persistence.GeneratedValue; // Permite autogenerar el ID
import jakarta.persistence.GenerationType; // Define la estrategia de generación
import jakarta.persistence.Id; // Marca la clave primaria
import jakarta.persistence.Table; // Permite definir el nombre de la tabla
import lombok.Getter; // Genera getters automáticamente
import lombok.NoArgsConstructor; // Genera un constructor vacío
import lombok.Setter; // Genera setters automáticamente

import java.math.BigDecimal; // Tipo ideal para valores monetarios

@Entity // Convierte esta clase en una entidad JPA
@Table(name = "productos") // Define el nombre de la tabla en la base de datos
@Getter // Genera getters para los atributos
@Setter // Genera setters para los atributos
@NoArgsConstructor // Crea un constructor sin parámetros
public class Producto { // Declara la entidad Producto

    @Id // Marca el campo como clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // La base de datos genera el ID automáticamente
    private Long id; // Identificador único del producto

    @Column(nullable = false, length = 200) // Campo obligatorio con longitud máxima
    private String nombre; // Nombre del producto

    @Column(unique = true, length = 50) // SKU único en la tabla
    private String sku; // Código único del producto

    @Column(nullable = false, precision = 10, scale = 2) // Campo numérico con 10 dígitos totales y 2 decimales
    private BigDecimal precio; // Precio del producto

} // Cierra la clase Producto