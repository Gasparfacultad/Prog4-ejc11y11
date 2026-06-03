package com.example.ejercicio10.Controller; // Define el paquete del controlador

import com.example.ejercicio10.Entity.Producto; // Importa la entidad Producto
import com.example.ejercicio10.Service.ProductoService; // Importa el servicio
import org.springframework.http.HttpStatus; // Importa códigos HTTP
import org.springframework.http.ResponseEntity; // Permite construir respuestas HTTP completas
import org.springframework.web.bind.annotation.GetMapping; // Mapea peticiones GET
import org.springframework.web.bind.annotation.PostMapping; // Mapea peticiones POST
import org.springframework.web.bind.annotation.RequestBody; // Lee el body del request
import org.springframework.web.bind.annotation.RequestMapping; // Define la ruta base
import org.springframework.web.bind.annotation.RestController; // Declara un controlador REST

import java.util.List; // Tipo de dato para devolver listas

@RestController // Indica que este controlador devuelve JSON
@RequestMapping("/api/productos") // Define la ruta base del recurso
public class ProductoController { // Declara la clase controladora

    private final ProductoService service; // Guarda una referencia al servicio

    public ProductoController(ProductoService service) { // Constructor para inyección de dependencias
        this.service = service; // Asigna el servicio recibido por Spring
    } // Cierra el constructor

    @PostMapping // Mapea el endpoint POST /api/productos
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) { // Recibe un producto en JSON
        Producto guardado = service.guardar(producto); // Guarda el producto usando el servicio
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado); // Devuelve 201 Created con el objeto guardado
    } // Cierra el método crear

    @GetMapping // Mapea el endpoint GET /api/productos
    public ResponseEntity<List<Producto>> listar() { // Devuelve la lista de productos
        return ResponseEntity.ok(service.listarTodos()); // Retorna 200 OK con todos los productos
    } // Cierra el método listar

} // Cierra la clase ProductoController
