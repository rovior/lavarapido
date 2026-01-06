package com.lavarapido.model.enums;

public enum EStatus {

    ABERTA("aberta"),
    FECHADA("fechada"),
    CANCELADA("cancelada");

    private final String name;

    EStatus(String nome){
        this.name = nome;
    }

    public String getName(EStatus status){
        return status.name;
    }
}
