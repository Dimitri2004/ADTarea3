package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.example.model.Actores;
import org.example.model.Peliculas;
import org.example.service.ConexionService;
import org.example.service.PeliculasMongoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Service
public class Secuencia {

    private final ConexionService conexionService;
    private final PeliculasMongoService peliculasMongoService;

    @Autowired
    public Secuencia(ConexionService conexionService, PeliculasMongoService peliculasMongoService) {
        this.conexionService = conexionService;
        this.peliculasMongoService = peliculasMongoService;
    }

    public void executar() {
        System.out.println("--- INICIO DE LA SECUENCIA ---");

        // 1. Inserir datos de 2 peliculas con 3 actores cada unha en postgreSQL.
        crearDatosDePrueba();

        // 2. Ler os datos dunha película, consultándoa por id, con tódo-los seus actores en postgres e insertala en mongodb.
        transferirPeliculaPorId(1L); // Asumimos que existe una película con id 1

        // 3. Ler os datos dunha película, consultándoa por nome, con tódo-los seus actores en postgres e insertala en mongodb.
        transferirPeliculaPorTitulo("Pelicula de Prueba 2");

        // 4. Ler os datos de películas en mongodb, cós seus actores, e exportalas nun arquivo JSON
        exportarPeliculasMongoAJson();

        System.out.println("--- FIN DE LA SECUENCIA ---");
    }

    private void crearDatosDePrueba() {
        System.out.println("\n[Paso 1: Creando datos de prueba en PostgreSQL]");

        // Actores
        Actores actor1 = new Actores();
        actor1.setNome("Actor Uno");
        Actores actor2 = new Actores();
        actor2.setNome("Actor Dos");
        Actores actor3 = new Actores();
        actor3.setNome("Actor Tres");
        Actores actor4 = new Actores();
        actor4.setNome("Actor Cuatro");
        Actores actor5 = new Actores();
        actor5.setNome("Actor Cinco");
        Actores actor6 = new Actores();
        actor6.setNome("Actor Seis");

        // Películas
        Peliculas pelicula1 = new Peliculas();
        pelicula1.setTitulo("Pelicula de Prueba 1");
        pelicula1.setXenero("Ciencia Ficción");
        pelicula1.setAno(2023);
        pelicula1.setActores(Arrays.asList(actor1, actor2, actor3));

        Peliculas pelicula2 = new Peliculas();
        pelicula2.setTitulo("Pelicula de Prueba 2");
        pelicula2.setXenero("Comedia");
        pelicula2.setAno(2024);
        pelicula2.setActores(Arrays.asList(actor4, actor5, actor6));

        Peliculas createdPelicula1 = conexionService.createPeliculas(pelicula1);
        Peliculas createdPelicula2 = conexionService.createPeliculas(pelicula2);

        System.out.println("Películas creadas en PostgreSQL: " + createdPelicula1.getTitulo() + " y " + createdPelicula2.getTitulo());
    }

    private void transferirPeliculaPorId(Long id) {
        System.out.println("\n[Paso 2: Transfiriendo película por ID desde PostgreSQL a MongoDB]");
        Peliculas pelicula = conexionService.getPeliculasById(id);
        if (pelicula != null) {
            System.out.println("Película obtenida de PostgreSQL (ID: " + id + "): " + pelicula.getTitulo());
            Peliculas savedPelicula = peliculasMongoService.savePelicula(pelicula);
            System.out.println("Película guardada en MongoDB con ID: " + savedPelicula.getId());
        } else {
            System.out.println("No se encontró la película con ID " + id + " en PostgreSQL.");
        }
    }

    private void transferirPeliculaPorTitulo(String titulo) {
        System.out.println("\n[Paso 3: Transfiriendo película por Título desde PostgreSQL a MongoDB]");
        Peliculas pelicula = conexionService.getPeliculasByTitulo(titulo);
        if (pelicula != null) {
            System.out.println("Película obtenida de PostgreSQL (Título: " + titulo + "): " + pelicula.getTitulo());
            Peliculas savedPelicula = peliculasMongoService.savePelicula(pelicula);
            System.out.println("Película guardada en MongoDB con ID: " + savedPelicula.getId());
        } else {
            System.out.println("No se encontró la película con título '" + titulo + "' en PostgreSQL.");
        }
    }

    private void exportarPeliculasMongoAJson() {
        System.out.println("\n[Paso 4: Exportando películas de MongoDB a JSON]");
        List<Peliculas> peliculasMongo = peliculasMongoService.getAllPeliculas();
        if (peliculasMongo.isEmpty()) {
            System.out.println("No hay películas en MongoDB para exportar.");
            return;
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(peliculasMongo);

        try (FileWriter writer = new FileWriter("peliculas_mongo.json")) {
            writer.write(json);
            System.out.println("Datos de MongoDB exportados correctamente a 'peliculas_mongo.json'");
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo JSON: " + e.getMessage());
        }
    }
}
