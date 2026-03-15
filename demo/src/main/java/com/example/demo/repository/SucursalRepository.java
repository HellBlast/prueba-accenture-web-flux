package com.example.demo.repository;

import com.example.demo.model.Sucursal;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface SucursalRepository extends ReactiveCrudRepository<Sucursal, Integer> {
    Flux<Sucursal> findByFranquiciaId(Integer franquiciaId);
}
