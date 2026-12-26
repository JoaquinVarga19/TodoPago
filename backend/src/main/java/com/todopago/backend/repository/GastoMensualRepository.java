package com.todopago.backend.repository;

import com.todopago.backend.model.GastoMensual;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//@Repository 
public interface GastoMensualRepository extends JpaRepository<GastoMensual, Long> {

    /*
    Traer los gastos del mes ordenados: primero los arrastrados del mes anterior, luego por prioridad de categoria.
    */
    List<GastoMensual> findByUserIdAndMonthAndYearOrderByCarriedOverDescCategoryOrderAsc(Long userId, Integer month, Integer year);

    /*
    Buscar los gastos impagos de un mes para poder arrastrarlos al mes siguiente.
    */
    List<GastoMensual> findByUserIdAndMonthAndYearAndPaidFalse(Long userId, Integer month, Integer year);

    /*
    Buscar un gasto mensual por su id y el id del usuario para asegurarse de que el gasto pertenece al usuario.
    */
    Optional<GastoMensual> findByIdAndUserId(Long id, Long userId);
}
