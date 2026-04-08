package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.divergentsl.fibc.crm.enums.NotificationCategory;
import com.divergentsl.fibc.crm.enums.NotificationType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "notification", schema = "common")
public class Notification extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notification_id")
    private Long notificationId;

    @Column(name = "title")
    private String title;

    @Column(name = "message")
    private String message;

    @Column(name = "sender_user_id")
    private Long senderUserId;

    @Column(name = "sender_date")
    private LocalDateTime senderDate;

    @Column(name = "notification_type")
    private NotificationType notificationType;

    @Column(name = "organisation_id")
    private Long organisationId;

    @Column(name = "route_url")
    private String routeUrl;

    @Column(name = "document_id")
    private Long documentId;
    
    @Column(name = "notification_category")
    private NotificationCategory notificationCategory;
    
    @Transient 
    private Boolean isViewed;

    @Transient
    private LocalDateTime viewDate;
    
    @Transient
    private String senderUserName;
    
}