package br.com.valcir.product_catalog.product.infra.persistence.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="brands", schema = "core")
public class BrandEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name="name", nullable = false)
    private String name;

    @Column(name="active", nullable = false)
    private boolean active;

    @OneToMany(mappedBy = "brand")
    private List<ProductEntity> products;

    public BrandEntity(){}
}
