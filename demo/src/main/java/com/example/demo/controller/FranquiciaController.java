package com.example.demo.controller;

import com.example.demo.model.Franquicia;
import com.example.demo.model.ProductoStockFranquisia;
import com.example.demo.service.FranquiciaService;
import com.example.demo.service.ProductoService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("api/franquicias")
public class FranquiciaController {

    private final FranquiciaService franquiciaService;
    private final ProductoService productoService;

    public FranquiciaController(FranquiciaService franquiciaService, ProductoService productoService) {
        this.franquiciaService = franquiciaService;
        this.productoService = productoService;
    }

    @PostMapping
    public Mono<Franquicia> crearFranquicia(@RequestBody Franquicia franquicia) {
        return franquiciaService.crearFranquicia(franquicia);
    }

    @PutMapping("/{id}")
    public Mono<Franquicia> actualizarFranquicia(@PathVariable Integer id, @RequestBody Franquicia franquicia) {
        return franquiciaService.actualizarFranquicia(id, franquicia);
    }

    @GetMapping("/{franquiciaId}/productos-mayor-stock")
    public Flux<ProductoStockFranquisia > obtenerProductosMayorStock(@PathVariable Integer franquiciaId) {
        return productoService.obtenerProductoMayorStock(franquiciaId);
    }
}
