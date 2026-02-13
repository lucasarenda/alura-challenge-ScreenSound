package com.example.ConsultaMusica.model;

public enum Tipo {
    SOLO("solo"),
    DUPLA("dupla"),
    BANDA("banda");

    private String tipo;

    Tipo(String tipo){
        this.tipo = tipo;
    }
    public static Tipo fromString(String text){
        for (Tipo tipos : Tipo.values()) {
            if(tipos.tipo.equalsIgnoreCase(text)){
                return tipos;
            }
        }
        throw new IllegalArgumentException("tipo não encontrado");
    }
}
