package com.example.proveedor.controller;

import com.example.proveedor.model.Proveedor;
import com.example.proveedor.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

//Controlador REST que maneja las peticiones HTTP relacionadas con la entidad Proveedor
@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    //Manda al repositorio reactivo que permite acceder a la base de datos
    @Autowired
    private ProveedorRepository repository;


    // Retorna un Flux (flujo reactivo que puede contener 0..N elementos)
    @GetMapping
    public Flux<Proveedor> getAll() {
        return repository.findAll();
    }

    // Retorna un Mono (0..1 elemento) con el proveedor encontrado
    @GetMapping("/{id}")
    public Mono<Proveedor> getById(@PathVariable Long id) {
        return repository.findById(id);
    }

    // Recibe un objeto JSON en el cuerpo de la petición, lo convierte en un Proveedor y lo guarda en la BD
    @PostMapping
    public Mono<Proveedor> create(@RequestBody Proveedor proveedor) {
        return repository.save(proveedor);
    }

    // Busca el proveedor por ID, si lo encuentra, actualiza sus datos y lo guarda de nuevo
    @PutMapping("/{id}")
    public Mono<Proveedor> update(@PathVariable Long id, @RequestBody Proveedor proveedor) {
        return repository.findById(id) // Busca en la BD el proveedor por ID
                .flatMap(existing -> { // Si lo encuentra, actualiza sus campos
                    existing.setNombre(proveedor.getNombre());
                    existing.setDireccion(proveedor.getDireccion());
                    existing.setTelefono(proveedor.getTelefono());
                    existing.setEmail(proveedor.getEmail());
                    return repository.save(existing); // Guarda el proveedor actualizado
                });
    }

    // Retorna un Mono<Void> indicando que la operación terminó (sin devolver datos)
    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return repository.deleteById(id);
    }
}
