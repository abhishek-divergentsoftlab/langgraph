package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

@Entity
@Table(name = "enquiry_uom_details", schema = "sales")
@Getter
@Setter
@NoArgsConstructor
public class EnquiryUomDetails extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "enquiry_uom_details_id")
    private Long enquiryUomDetailsId;
    @Column(name = "enquiry_id", nullable = false)
    private Long enquiryId;
    @Column(name = "panel_default_uom_id", nullable = false)
    private Long panelDefaultUomId;
    @Column(name = "default_uom_id", nullable = false, length = 500)
     private Long defaultUomId;
    @Column(name = "panel_converter_id", nullable = true)
    private Long panelConverterId;
    @Column(name = "converter_uom_id", nullable = true)
    private Long converterUomId;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    
    @Transient
    private String panelDefaultUomName;
    
    @Transient
    private String converterUomName;
    
    @Transient
    private String defaultUomName;
}