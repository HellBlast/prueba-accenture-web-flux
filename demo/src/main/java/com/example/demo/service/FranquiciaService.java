package com.example.demo.service;

import com.example.demo.model.Franquicia;
import com.example.demo.repository.FranquiciaRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class FranquiciaService {

    private final FranquiciaRepository franquiciaRepository;

    public FranquiciaService(FranquiciaRepository franquiciaRepository) {
        this.franquiciaRepository = franquiciaRepository;
    }

    public Mono<Franquicia> crearFranquicia(Franquicia franquicia) {
        return franquiciaRepository.save(franquicia);
    }

    public Mono<Franquicia> actualizarFranquicia(Integer id, Franquicia franquicia) {
        return franquiciaRepository.findById(id)
                .flatMap(existingFranquicia -> {
                    existingFranquicia.setName(franquicia.getName());
                    return franquiciaRepository.save(existingFranquicia);
                });
    }

}
