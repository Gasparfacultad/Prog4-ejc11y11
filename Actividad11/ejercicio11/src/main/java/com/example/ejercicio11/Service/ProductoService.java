package com.example.ejercicio11.Service; 

import com.example.ejercicio11.Entity.Producto;
import com.example.ejercicio11.Repository.ProductoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    public Page<Producto> listarPaginado(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}