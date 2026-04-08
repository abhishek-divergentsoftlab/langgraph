package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "quotation_adjustment", schema = "sales")
@Setter
@Getter
@NoArgsConstructor
public class QuotationAdjustment extends Auditable implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "quotation_adjustment_id")
    private Long quotationAdjustmentId;

	@NotNull(message = "Quotation ID is required")
    @Column(name = "quotation_id", nullable = false)
    private Long quotationId;

	@NotNull(message = "Adjustment Type is required")
    @Column(name = "adjustment_type")
    private String adjustmentType;

	@NotNull(message = "Sequence ID is required")
    @Column(name = "sequence_id")
    private Integer sequenceId;

    @Column(name = "comment")
    private String comment;

    @NotNull(message = "Adjustment Amount is required")
    @Column(name = "adjustment_amount")
    private BigDecimal adjustmentAmount;

    @Column(name = "adjusted_by")
    private String adjustedBy;

    @Column(name = "status")
    private String status;

    @NotNull(message = "Adjustment UOM is required")
    @Column(name = "adjustment_uom")
    private String adjustmentUom;

    @NotNull(message = "Customer Currency Price is required")
    @Column(name = "customer_currency_price")
    private BigDecimal customerCurrencyPrice;

    @NotNull(message = "Customer Currency UOM is required")
    @Column(name = "customer_currency_uom")
    private String customerCurrencyUom;
    
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    
    @Transient
    private String quotationName;
}
