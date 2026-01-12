package com.lavarapido.model.domain;

import com.lavarapido.model.enums.ETipoCombustivel;
import jakarta.persistence.*;

@Embeddable
public class Motor {

    private String cilindrada; // ex: 2.1  ,  2.0
    private Integer cavalos;

    @Enumerated(EnumType.STRING)
    @Column( name = "motor_combustivel")
    private ETipoCombustivel tipoCombustivel;

    // Contrutor protegido: o JPA em modelo consegue usar, mas
    // classes fora do pacote não
    protected Motor(){}

    public String getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }

    public Integer getCavalos() {
        return cavalos;
    }

    public void setCavalos(Integer cavalos) {
        this.cavalos = cavalos;
    }

    public ETipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(ETipoCombustivel tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
}

///// ******    Use @Embeddable (Sem ID) se:
///
/// O motor for apenas um conjunto de especificações do modelo.
///
/// Tu nunca fores pesquisar um "motor" isoladamente no banco (ex: SELECT * FROM motores WHERE potencia > 100).   *******////