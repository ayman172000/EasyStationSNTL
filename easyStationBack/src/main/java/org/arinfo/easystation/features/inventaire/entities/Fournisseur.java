package org.arinfo.easystation.features.inventaire.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import net.minidev.json.annotate.JsonIgnore;
import org.arinfo.easystation.features.core.entities.Product;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Fournisseur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fournisseurId;
    @Column(unique = true)
    private String nomComplet;
    @Column(unique = true)
    private String ice;
    @Column(unique = true)
    private String identifiantFiscal;
    @Column(unique = true)
    private String RC;
    @Column(unique = true)
    private String cnss;
    @Column(unique = true)
    private String patente;
    private String tel;
    @Column(unique = true)
    private String mail;
    @ManyToMany()
    private List<Product> products;
    @OneToMany(mappedBy = "fournisseur")
    private List<Commande> commandes=new ArrayList<>();
}
