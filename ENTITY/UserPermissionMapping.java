package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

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
@Table(name = "user_permission_mapping", schema = "auth")
@Getter
@Setter
@NoArgsConstructor
public class UserPermissionMapping extends Auditable implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_permission_mapping_id")
	private Long userPermissionMappingId;

	@Column(name = "user_id")
	private Long userId;

	@Column(name = "permission_id")
	private Long permissionId;

}
