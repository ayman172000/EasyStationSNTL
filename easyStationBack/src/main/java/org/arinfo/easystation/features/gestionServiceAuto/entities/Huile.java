package org.arinfo.easystation.features.gestionServiceAuto.entities;

import lombok.AllArgsConstructor;
import lombok.*;
import lombok.NoArgsConstructor;
import org.arinfo.easystation.features.core.entities.Product;

import javax.persistence.Entity;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class Huile extends Product {
    private String typeHuil;
}
