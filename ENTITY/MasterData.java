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
@Table(name = "master_data", schema = "master")
@Getter
@Setter
@NoArgsConstructor
public class MasterData extends Auditable implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "master_id")
	private Long masterId;
	@Column(name = "key",nullable = false)
	private String key;
	@Column(name = "value",nullable = false)
	private String value;
	@Column(name = "group")
	private String group;
	@Column(name = "parent_group")
	private String parentGroup;
	@Column(name = "sub_group")
	private String subGroup;
	
}
