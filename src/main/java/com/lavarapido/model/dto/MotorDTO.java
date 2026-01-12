package com.lavarapido.model.dto;

import com.lavarapido.model.enums.ETipoCombustivel;

public class MotorDTO {

    private String cilindrada;
    private ETipoCombustivel tipoCombustivel;

    public MotorDTO() {}

    public MotorDTO(String cilindrada, ETipoCombustivel tipoCombustivel) {
        this.cilindrada = cilindrada;
        this.tipoCombustivel = tipoCombustivel;
    }

    public String getCilindrada() { return cilindrada; }
    public void setCilindrada(String cilindrada) { this.cilindrada = cilindrada; }

    public ETipoCombustivel getTipoCombustivel() { return tipoCombustivel; }
    public void setTipoCombustivel(ETipoCombustivel tipoCombustivel) { this.tipoCombustivel = tipoCombustivel; }
}