package com.example.banqueservice.entities;

import lombok.Data;

@Data
public class CompteRequest {
    private Double solde;
    private String dateCreation;
    private TypeCompte type;
}

