package br.com.lcfl.sbd.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Entity
@Table(name = "funcionario")
@NamedQuery(name = "Funcionario.qtdDepenIgualA", query = "from Funcionario f where f.qtdDepen = ?1")
@NamedNativeQuery(name = "Funcionario.nomeLike", query = "select * from funcionario f where nome like ?1", resultClass = Funcionario.class)
public class Funcionario {
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_func", nullable = false)
    private Long id;

    @Column(name = "nome", length = 50, nullable = false)
    private String nome;

    @Column(name = "qtd_depen", nullable = false)
    private Short qtdDepen;

    @Column(name = "salario", precision = 10, scale = 2, nullable = false)
    private BigDecimal salario;

    @Column(name = "cargo", length = 50, nullable = false)
    private String cargo;

    @ManyToOne
    @JoinColumn(name = "id_dep", nullable = false)
    private Departamento departamento;
}