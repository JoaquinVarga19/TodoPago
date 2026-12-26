package com.todopago.backend.repository;

import com.todopago.backend.model.CategoriaPrioridad;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//@Repository
public interface CategoriaPrioridadRepository extends JpaRepository<CategoriaPrioridad, Long> {

    /*
    Traer todas las categorias de prioridad ordenadas por el campo "order" de manera ascendente.
    */
    List<CategoriaPrioridad> findAllByOrderByOrderAsc();

    /*
    Buscar una categoria de prioridad por su nombre.
    */
    Optional<CategoriaPrioridad> findByName(String name);
}