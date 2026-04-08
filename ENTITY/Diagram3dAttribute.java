package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.*;

@Entity
@Table(name = "diagram_3d_attribute", schema = "master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Diagram3dAttribute extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "diagram_3d_attribute_id", nullable = false)
    private Long diagram3dAttributeId;

    @NotBlank(message = "Attribute Key must not be blank")
    @Size(max = 255, message = "Attribute Key must not exceed 255 characters")
    @Column(name = "diagram_3d_attribute_key", nullable = false, length = 255)
    private String diagram3dAttributeKey;

    @NotBlank(message = "Attribute Name must not be blank")
    @Size(max = 255, message = "Attribute Name must not exceed 255 characters")
    @Column(name = "attribute_name", nullable = false, length = 255)
    private String attributeName;

    @Column(name = "description", columnDefinition = "LONGTEXT")
    private String description;

    @NotBlank(message = "Group Name must not be blank")
    @Size(max = 255, message = "Group Name must not exceed 255 characters")
    @Column(name = "group_name", nullable = false, length = 255)
    private String groupName;

    @NotBlank(message = "Attribute Type must not be blank")
    @Size(max = 255, message = "Attribute Type must not exceed 255 characters")
    @Column(name = "attribute_type", nullable = false, length = 255)
    private String attributeType;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Transient
    private String attributeTypeValue;
}