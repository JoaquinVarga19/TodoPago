package com.todopago.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor; 
import lombok.Getter; 
import lombok.NoArgsConstructor; 
import lombok.Setter; 
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "gastos_mensuales")
public class GastoMensual { 

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_categoria", nullable = false)
    private CategoriaPrioridad category;

    @Column(name = "nombre_servicio", nullable = false)
    private String nameService;

    @Column (name = "monto_a_pagar", nullable = false, precision = 12, scale = 2)
    private BigDecimal amountToBePaid;

    @Column(nullable = false)
    private Integer month;

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false)
    private Boolean paid;

    @Column(name = "arrastrado_mes_anterior", nullable = false)
    private Boolean carriedOver = false; 
}