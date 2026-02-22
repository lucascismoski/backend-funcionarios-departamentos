package br.com.lcfl.sbd.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Entity
@Table(name = "departamento")
public class Departamento {
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dep", nullable = false)
    private Long id;

    @Column(name = "nome", length = 50, nullable = false)
    private String nome;
}
