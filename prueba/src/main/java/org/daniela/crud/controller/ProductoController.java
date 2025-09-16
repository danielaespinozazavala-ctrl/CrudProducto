package org.daniela.crud.controller;

import org.daniela.crud.model.Producto;
import org.daniela.crud.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository repository;

    @GetMapping
    public List<Producto> getAllProductos() {
        return repository.findAll();
    }

    @GetMapping("/buscar")
    public List<Producto> findByNombre(@RequestParam String nombre) {
        return repository.findByNombre(nombre);
    }

    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {
        return repository.save(producto);
    }

    @DeleteMapping("/{id}")
    public void deleteProducto(@PathVariable int id) {
        repository.deleteById(id);
    }


    }
