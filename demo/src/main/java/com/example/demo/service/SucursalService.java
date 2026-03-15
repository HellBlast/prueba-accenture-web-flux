package com.example.demo.service;

import com.example.demo.model.Sucursal;
import com.example.demo.repository.SucursalRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    public Mono<Sucursal> crearSucursal(Sucursal sucursal) {
        return sucursalRepository.save(sucursal);
    }

    public Mono<Sucursal> actualizarSucursal(Integer id, Sucursal sucursal) {
        return sucursalRepository.findById(id)
                .flatMap(existingSucursal -> {
                    if (sucursal.getName() != null) {
                        existingSucursal.setName(sucursal.getName());
                    }
                    if (sucursal.getFranquiciaId() != null) {
                        existingSucursal.setFranquiciaId(sucursal.getFranquiciaId());
                    }
                    return sucursalRepository.save(existingSucursal);
                });
    }
}
