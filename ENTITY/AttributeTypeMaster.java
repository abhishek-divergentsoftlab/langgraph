package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "attribute_type_master", schema = "master")
public class AttributeTypeMaster extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "attribute_name",nullable = false)
    private String attributeName;
    @Column(name = "description",nullable = false)
    private String description;
    @Column(name = "group_name")
    private String groupName;
    @Column(name = "sub_group")
    private String subGroup;
    @Column(name = "status")
    private String status;
    @Column(name = "attribute_type_key",nullable = false)
    private String attributeTypeKey;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    @Column(name = "version",nullable = false)
    private String version;
}
