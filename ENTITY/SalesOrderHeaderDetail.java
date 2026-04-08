package com.divergentsl.fibc.crm.entity;

import com.divergentsl.fibc.crm.converter.EnquiryDetailValueConverter;
import com.divergentsl.fibc.crm.enums.FieldStage;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "sales_order_header_details", schema = "sales")
public class SalesOrderHeaderDetail  extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sales_order_header_detail_id", nullable = false)
    private Long salesOrderHeaderDetailId;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "enquiry_id", nullable = false)
    private Long enquiryId;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(name = "panel_id", nullable = false)
    private Long panelId;

    @Column(name = "panel_component_id", nullable = false)
    private Long panelComponentId;

    @Column(name = "component_id", nullable = false)
    private Long componentId;

    @Column(name = "component_field_id", nullable = false)
    private Long componentFieldId;

    @Column(name = "value")
    @Convert(converter = EnquiryDetailValueConverter.class)
    private Object value;

    @Column(name = "display_value")
    private String displayValue;

    @Column(name = "field_type")
    private String fieldType;

    @Column(name = "index_no")
    private Integer indexNo = 1;

    @Column(name = "thru_date")
    private LocalDateTime thruDate;

    @Column(name = "from_date", nullable = false)
    private LocalDateTime fromDate;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @Column(name = "create_stage")
    private FieldStage createStage = FieldStage.EDITABLE;

    @Column(name = "edit_stage")
    private FieldStage editStage = FieldStage.EDITABLE;

    @Column(name = "view_stage")
    private FieldStage viewStage = FieldStage.VISIBLE;

    @Column(name = "is_formatted_value")
    private Boolean isFormattedValue = false;

    @Column(name = "appled_uom_id")
    private Long appledUomId;

    @Transient
    private Uom appledUomObj;

    @Column(name = "attribute_type_key")
    private String attributeTypeKey;
}