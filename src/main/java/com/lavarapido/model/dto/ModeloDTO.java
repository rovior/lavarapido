package com.lavarapido.model.dto;

import com.lavarapido.model.enums.ECategoria;

public class ModeloDTO{

    private Long id;
    private String descricao;
    private Long marcaId;
    private ECategoria categoria;
    private MotorDTO motor;

    public ModeloDTO(){}

    public ModeloDTO(Long id,
                     String descricao,
                     Long marcaId,
                     ECategoria categoria,
                     MotorDTO motor){
        this.id = id;
        this.descricao = descricao;
        this.marcaId = marcaId;
        this.categoria = categoria;
        this.motor = motor;
    }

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

    public Long getMarcaId() {
        return marcaId;
    }

    public void setMarcaId(Long marcaId) {
        this.marcaId = marcaId;
    }

    public ECategoria getCategoria() {
        return categoria;
    }

    public void setCategoria(ECategoria categoria) {
        this.categoria = categoria;
    }

    public MotorDTO getMotor() {
        return motor;
    }

    public void setMotor(MotorDTO motor) {
        this.motor = motor;
    }
}

