package com.example.ejercicio10.Repository; 

import com.example.ejercicio10.Entity.Producto; 
import org.springframework.data.repository.CrudRepository; 
import org.springframework.stereotype.Repository; 

@Repository
public interface ProductoRepository extends CrudRepository<Producto, Long> { 
} 