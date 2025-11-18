package com.groupeisi.soap.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "banque")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Banque {

    @Id
    private Long numeroTel;   // Identifiant unique du client

    private Long solde;
}
