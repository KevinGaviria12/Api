package com.example.proveedor.repository;

import com.example.proveedor.model.Proveedor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProveedorRepository extends ReactiveCrudRepository<Proveedor, Long> {
}
