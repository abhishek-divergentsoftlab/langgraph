package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "party_user_mapping", schema = "administration") 
public class PartyUserMapping extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "party_user_mapping_id")
    private Long partyUserMappingId; 
    
    @Column(name = "mapping_date")
    private LocalDateTime mappingDate;

    @Column(name = "party_id")
    private Long partyId;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "organization_id")
    private Long organizationId;
    
    @Transient 
    private String assignUserName;

}