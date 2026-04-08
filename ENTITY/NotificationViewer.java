package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "notification_viewer", schema = "common")
public class NotificationViewer extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="notification_viewer_id")
	private Long notificationViewerId;
		
	@Column(name = "notification_id")
    private Long notificationId;  
	
	@Column(name = "viewer_user_id")             
    private Long viewerUserId;   
	
	@Column (name="is_view")
    private Boolean isView = false;   
    
	@Column(name="sender_date")
    private LocalDateTime senderDate;  
    
	@Column(name="view_date")
    private LocalDateTime viewDate;
	
	@Column(name = "organisation_id")
    private Long organisationId;

}