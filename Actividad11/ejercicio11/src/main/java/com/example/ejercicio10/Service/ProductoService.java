package com.example.ejercicio10.Service; // Define el paquete del servicio

import com.example.ejercicio10.Entity.Producto; // Importa la entidad Producto
import com.example.ejercicio10.Repository.ProductoRepository; // Importa el repositorio
import org.springframework.stereotype.Service; // Marca la clase como servicio
import org.springframework.transaction.annotation.Transactional; // Maneja transacciones

import java.util.ArrayList; // Permite convertir Iterable en List
import java.util.List; // Tipo List

@Service // Declara esta clase como bean de tipo servicio
@Transactional // Hace transaccionales las operaciones de la clase
public class ProductoService { // Declara la capa de negocio

    private final ProductoRepository repo; // Guarda una referencia al repositorio

    public ProductoService(ProductoRepository repo) { // Constructor para inyección de dependencias
        this.repo = repo; // Asigna el repositorio recibido por Spring
    } // Cierra el constructor

    public Producto guardar(Producto producto) { // Método para guardar un producto
        return repo.save(producto); // Guarda el producto en la base de datos
    } // Cierra el método guardar

    @Transactional(readOnly = true) // Optimiza la consulta porque solo lee datos
    public List<Producto> listarTodos() { // Método para listar todos los productos
        List<Producto> productos = new ArrayList<>(); // Crea una lista vacía para copiar los datos
        repo.findAll().forEach(productos::add); // Recorre el Iterable y agrega cada producto a la lista
        return productos; // Devuelve la lista completa
    } // Cierra el método listarTodos

} // Cierra la clase ProductoService