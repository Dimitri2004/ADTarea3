package org.example.service;

import org.example.model.Peliculas;
import org.example.repository.PeliculasMongoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculasMongoService {

    private final PeliculasMongoRepository peliculasMongoRepository;

    @Autowired
    public PeliculasMongoService(PeliculasMongoRepository peliculasMongoRepository) {
        this.peliculasMongoRepository = peliculasMongoRepository;
    }

    public Peliculas savePelicula(Peliculas pelicula) {
        return peliculasMongoRepository.save(pelicula);
    }

    public List<Peliculas> getAllPeliculas() {
        return peliculasMongoRepository.findAll();
    }
}
