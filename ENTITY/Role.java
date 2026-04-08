package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "role", schema = "auth")
@Getter
@Setter
@NoArgsConstructor
public class Role extends Auditable implements GrantedAuthority, Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long roleId;

    @Column(name = "role_name")
    private String roleName;

    @Column(name = "role_key")
    private String roleKey;

    @Column(name = "description")
    private String description;

    @Column(name = "is_default_role")
    private Boolean isDefaultRole = false;

    @Column(name = "organization_id")
    private Long organizationId;

    @Transient
    private List<Permission> allPermissions;

    @Override
    public String getAuthority() {
        return this.roleKey;
    }

}
