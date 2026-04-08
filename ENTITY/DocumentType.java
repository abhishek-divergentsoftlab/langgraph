package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "document_type", schema = "master")
@Getter
@Setter
public class DocumentType extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "document_type_id", nullable = false, unique = true)
    private Long documentTypeId;

    @Column(name = "document_type_key", nullable = false, unique = true)
    private String documentTypeKey;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "entity_name", nullable = false)
    private String entityName;

    @Column(name = "method_name", nullable = false)
    private String methodName;
    
}
