package com.todopago.backend.model;
 
import lombok.Getter; 
import lombok.Setter;
import lombok.NoArgsConstructor; 
import lombok.AllArgsConstructor;
import jakarta.persistence.*; 

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor
@Entity 
@Table(name = "categorias_prioridad")
public class CategoriaPrioridad {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, unique = true)
    private String name;

    @Column (name = "orden", nullable = false)
    private Integer order;
}
