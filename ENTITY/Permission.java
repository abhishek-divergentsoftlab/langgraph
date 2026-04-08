package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import com.divergentsl.fibc.crm.enums.PermissionEnums;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "permission", schema = "auth")
@Getter
@Setter
@NoArgsConstructor
public class Permission extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "permission_id")
	private Long permissionId;

	@Column(name = "permission_name")
	private String permissionName;

	@Column(name = "permission_key")
	private String permissionKey;

	@Column(name = "description")
	private String description;

	@Column(name = "scope")
	private PermissionEnums permissionEnums;

	@Column(name = "parent_permission_key")
	private String parentPermissionKey;

}
