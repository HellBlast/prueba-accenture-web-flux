package com.example.demo.repository;

import com.example.demo.model.Producto;
import com.example.demo.model.ProductoStockFranquisia;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ProductoRepository extends ReactiveCrudRepository<Producto, Integer> {
    Flux<Producto> findBySucursalId(Integer sucursalId);

    @Query("SELECT p.name AS producto, p.stock AS stock, s.name AS sucursal " +
            "FROM producto p " +
            "JOIN sucursal s ON p.sucursal_id = s.id " +
            "WHERE s.franquicia_id = :franquiciaId " +
            "AND p.stock = (SELECT MAX(p2.stock) " +
                            "FROM producto p2 " +
                            "WHERE p2.sucursal_id = s.id) ")
    Flux<ProductoStockFranquisia> findProductoMayorStockPorFranquicia(Integer franquiciaId);
}
