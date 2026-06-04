package com.example.ejercicio10.Repository; // Define el paquete del repositorio

import com.example.ejercicio10.Entity.Producto; // Importa la entidad Producto
import org.springframework.data.repository.CrudRepository; // Importa CrudRepository de Spring Data
import org.springframework.stereotype.Repository; // Permite marcar la interfaz como repositorio

@Repository // Indica a Spring que esta interfaz pertenece a la capa de acceso a datos
public interface ProductoRepository extends CrudRepository<Producto, Long> { // Extiende CRUD básico para Producto con ID Long
} // Cierra la interfaz