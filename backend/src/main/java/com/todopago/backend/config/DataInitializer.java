package com.todopago.backend.config;

import com.todopago.backend.model.CategoriaPrioridad;
import com.todopago.backend.repository.CategoriaPrioridadRepository;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

import lombok.RequiredArgsConstructor;

/**
 * Clase para inicializar la carga de las tres categorias de prioridad de deudas 1:esenciales, 2:servicios, 3:tarjetas/cuotas.
 */
@Component
@RequiredArgsConstructor 
public class DataInitializer implements CommandLineRunner {

    private final CategoriaPrioridadRepository categoriaRepository;

    @Override 
    public void run(String... args) {
        createIfNotExists("Esenciales", 1);
        createIfNotExists("Servicios", 2);
        createIfNotExists("Tarjetas/Cuotas", 3);
    }

    private void createIfNotExists(String name, Integer order) {
        if (categoriaRepository.findByName(name).isEmpty()) {
            CategoriaPrioridad categoria = new CategoriaPrioridad();
            categoria.setName(name);
            categoria.setOrder(order);
            categoriaRepository.save(categoria);
        }
    }
}
