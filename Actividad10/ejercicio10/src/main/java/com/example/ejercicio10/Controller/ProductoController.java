package com.example.ejercicio10.Controller; 

import com.example.ejercicio10.Entity.Producto; 
import com.example.ejercicio10.Service.ProductoService; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RestController; 

import java.util.List;

@RestController 
@RequestMapping("/api/productos")
public class ProductoController { 

    private final ProductoService service; 

    public ProductoController(ProductoService service) { 
        this.service = service; 
    } 

    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) { 
        Producto guardado = service.guardar(producto); 
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado); 
    }

    @GetMapping 
    public ResponseEntity<List<Producto>> listar() { 
        return ResponseEntity.ok(service.listarTodos()); 
    } 

}
