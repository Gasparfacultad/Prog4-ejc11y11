package com.example.ejercicio10.Service;

import com.example.ejercicio10.Entity.Producto; 
import com.example.ejercicio10.Repository.ProductoRepository;
import org.springframework.stereotype.Service; 
import org.springframework.transaction.annotation.Transactional; 

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional 
public class ProductoService {

    private final ProductoRepository repo; 

    public ProductoService(ProductoRepository repo) {
        this.repo = repo; 
    } 

    public Producto guardar(Producto producto) { 
        return repo.save(producto); 
    } 

    @Transactional(readOnly = true) 
    public List<Producto> listarTodos() {
        List<Producto> productos = new ArrayList<>(); 
        repo.findAll().forEach(productos::add); 
        return productos; 
    } 
} 