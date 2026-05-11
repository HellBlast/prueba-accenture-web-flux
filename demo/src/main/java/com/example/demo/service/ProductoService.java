package com.example.demo.service;

import com.example.demo.model.Producto;
import com.example.demo.model.ProductoStockFranquicia;
import com.example.demo.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public Mono<Producto> crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public Mono<Producto> actualizarProducto(Integer id, Producto producto) {
        return productoRepository.findById(id)
                .flatMap(existingProducto -> {
                    if(producto.getName() != null) {
                        existingProducto.setName(producto.getName());
                    }
                    if(producto.getStock() != null) {
                        existingProducto.setStock(producto.getStock());
                    }
                    if(producto.getSucursalId() != null) {
                        existingProducto.setSucursalId(producto.getSucursalId());
                    }
                    return productoRepository.save(existingProducto);
                });
    }

    public Mono<Void> eliminarProducto(Integer id) {
        return productoRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado")))
                .flatMap(productoRepository::delete);
    }

    public Flux<ProductoStockFranquicia> obtenerProductoMayorStock(Integer franquiciaId) {
        return productoRepository.findProductoMayorStockPorFranquicia(franquiciaId);
    }
}
