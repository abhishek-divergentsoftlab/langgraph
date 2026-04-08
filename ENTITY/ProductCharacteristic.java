package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "product_characteristic",schema = "qc")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductCharacteristic extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_characteristic_id")
    private Long productCharacteristicId;

    @Column(name = "product_characteristic_name", nullable = false)
    @NotEmpty(message = "{error.panel.name.empty}")
    private String productCharacteristicName;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "description", nullable = false, length = 500)
    private String description;

    @Column(name = "product_characteristic_key", nullable = false)
    private String productCharacteristicKey;

    @Column(name = "status")
    private String status;
}
