package com.lavarapido.model.domain;

import com.lavarapido.model.enums.ECategoria;
import jakarta.persistence.*;

@Entity
@Table(name = "modelo")
public class Modelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;

    // Associação simples: Muitos modelos podem pertencer a uma marca
    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    //Enum: Mapeado como String no banco para facilitar a leitura
    @Enumerated(EnumType.STRING)
    private ECategoria categoria;

    // Os campos de Motor estaram aqui usado quando a classe for apenas uma
    // especificação de outra classe, nesse caso como motor é apenas uma
    // especificação de modelo é a alternativa mais segura do que criar motor como uma entity
    @Embedded
    private Motor motor = new Motor();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public ECategoria getCategoria() {
        return categoria;
    }

    public void setCategoria(ECategoria categoria) {
        this.categoria = categoria;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }
}
