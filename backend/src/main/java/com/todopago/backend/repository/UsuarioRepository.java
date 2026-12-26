package com.todopago.backend.repository;

import com.todopago.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository; 

import java.util.Optional;

//@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


    /*
    Buscar un usuario por su email.
    */
    Optional<Usuario> findByEmail(String email);
    
    /*
    Verificar si un usuario existe por su email.
    */
    boolean existsByEmail(String email);
}
