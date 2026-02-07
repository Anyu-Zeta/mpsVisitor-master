package com.tiamex.visitorTracking.ws.container;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.persistence.model.Appointment;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author FenriV
 */
@Setter
@Getter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
public class AppointmentM implements Serializable{
    
    private long id;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
    private LocalDateTime creationDate;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
    private LocalDateTime appointmentDate;
    
    private String subject;
    
    private String note;
    
    /* Visitor data*/
    private long visitorId;
    
    private String visitorName;
    
    /* Custom fields*/
    private String customField01;
    
    private String customField02;
    
    private String customField03;
    
    private String customField04;
    
    private String customField05;
    
    private String customField06;
    
    private String customField07;
    
    private String customField08;
    
    private String customField09;
    
    private String customField10;
    
    private long hostId;
    
    private long company;
    
    private boolean active;
        
    private String hostName;
            
    private String hostLocation;
    
    @JsonIgnore
    public void convertAppointmentToMobile(Appointment obj){
        this.id = obj.getId();
        this.creationDate = obj.getCreationDate();
        this.appointmentDate = obj.getAppointmentDate();
        this.subject = obj.getSubject();
        this.note = obj.getNote();
        this.visitorId = obj.getVisitorId();
        this.visitorName = obj.getVisitorName();
        this.customField01 = obj.getCustomField01();
        this.customField02 = obj.getCustomField02();
        this.customField03 = obj.getCustomField03();
        this.customField04 = obj.getCustomField04();
        this.customField05 = obj.getCustomField05();
        this.customField06 = obj.getCustomField06();
        this.customField07 = obj.getCustomField07();
        this.customField08 = obj.getCustomField08();
        this.customField09 = obj.getCustomField09();
        this.customField10 = obj.getCustomField10();
        this.hostId = obj.getHost();
        this.company = obj.getCompany();
        this.active = obj.isActive();
        this.hostName = obj.getObjHost().getName();
        this.hostLocation = obj.getObjHost().getObjLocation().getName();
    }
}
