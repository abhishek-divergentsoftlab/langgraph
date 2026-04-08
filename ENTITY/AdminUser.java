package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "admin_user", schema = "app")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminUser {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "admin_user_id")
	private Long adminUserId;

	@Column(name = "username", nullable = false)
	@NotNull
	private String username;

	@Column(name = "password", nullable = false)
	@NotNull
	private String password;

	@Column(name = "full_name", nullable = false)
	@NotNull
	private String fullName;

	@Column(name = "role")
	private String role;
}
