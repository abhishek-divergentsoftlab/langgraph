package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "user_preference", schema = "auth")
public class UserPreference extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "user_preference_id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userPreferenceId;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "key")
    private String key;

    @Column(name = "value")
    private String value;
}
