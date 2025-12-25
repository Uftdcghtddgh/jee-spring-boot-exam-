package com.bibliotheque.entities;

public enum StatusLivre {
    DISPONIBLE("Disponible"),
    EMPRUNTE("Emprunté"),
    PERDU("Perdu");

    private final String label;

    StatusLivre(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}