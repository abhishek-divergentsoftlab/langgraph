package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "test_header",schema = "qc")
@NoArgsConstructor
public class TestHeader extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_header_id")
    private Long testHeaderId;

    @Column(name = "test_header_name", nullable = false)
    @NotEmpty(message = "{error.panel.name.empty}")
    private String testHeaderName;

    @Column(name = "test_header_key", nullable = false)
    private String testHeaderKey;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(name = "description", nullable = false, length = 500)
    private String description;

    @Column(name = "status",nullable = false,length = 500)
    private String status;

    @Column(name = "test_type",nullable = false,length = 500)
    private String testType;

    @Column(name = "product_id")
    private Long productId;

    @Column(name = "product_type_id")
    private Long productTypeId;

    @Column(name = "test_category",nullable = false)
    private String testCategory;

    @Transient
    private List<TestHeaderDetail> testHeaderDetailList;

    @Transient
    private String productName;

    @Transient
    private String productTypeName;

    @Transient
    private TestHeaderDetail testHeaderDetail;

    @Column(name = "panel_id")
    private Long panelId;

    @Column(name = "test_perform_type")
    private String testPerformType;

    @Transient
    private String panelName;
}