package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "users", schema = "auth")
public class User extends Auditable implements UserDetails, Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "user_id")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;

	@Column(name = "username")
	private String username;

	@Column(name = "password")
	private String password;

	@Column(name = "full_name")
	private String fullName;

	@Column(name = "email")
	private String email;

	@Column(name = "contact_no")
	private String contactNo;

	@Column(name = "enable")
	private Boolean enable = true;

	@Column(name = "organization_id")
	private Long organizationId;
	
	@Column(name = "party_id")
	private Long partyId;

	@Column(name = "profile_image_url")
	private String profileImageUrl;
	
	@Column(name = "is_root_user")
	private Boolean isRootUser = false; 
	
	@Transient
	private Set<Role> roles;
	
	@Transient
	private Set<Permission> permissions;

    @Transient
    private List<Permission> permissionList;

    @Transient
    private String partyName;

	@Transient
	private Party party;

	@Transient
	private Organization organization;

	@Transient
	private Boolean isMapped;

	@Transient
	private String roleNamesStr;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return this.roles;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return this.enable;
	}


}
