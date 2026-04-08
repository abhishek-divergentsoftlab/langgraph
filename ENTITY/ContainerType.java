package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "container_type", schema = "sales")
@Getter
@Setter
public class ContainerType extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "container_type_id", nullable = false, unique = true)
    private Long containerTypeId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "container_type_key", nullable = false, unique = true)
    private String containerTypeKey;

    @Column(name = "size")
    private String size;

    @Column(name = "uom_id")
    private Long uomId;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "is_default", nullable = false)
    private Boolean isDefault = false;
}
