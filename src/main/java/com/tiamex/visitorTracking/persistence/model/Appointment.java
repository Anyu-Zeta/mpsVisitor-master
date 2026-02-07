package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** @author cerimice **/

@Setter
@Getter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
@Entity
@Table(name="appointment")
public class Appointment implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private LocalDateTime creationDate;
    
    @Column(nullable=false)
    private LocalDateTime appointmentDate;
    
    @Column(nullable=false)
    private String subject;
    
    @Column(nullable=false,columnDefinition="text")
    private String note;
    
    /* Visitor data*/
    @Column(nullable=false)
    private long visitorId;
    
    @Column(nullable=false)
    private String visitorName;
    
    @Column(nullable=false)
    private String visitorEmail;
    
    @Column(nullable=false)
    private String visitorPhone;
    
    /* Custom fields*/
    @Column(nullable=false)
    private String customField01;
    
    @Column(nullable=false)
    private String customField02;
    
    @Column(nullable=false)
    private String customField03;
    
    @Column(nullable=false)
    private String customField04;
    
    @Column(nullable=false)
    private String customField05;
    
    @Column(nullable=false)
    private String customField06;
    
    @Column(nullable=false)
    private String customField07;
    
    @Column(nullable=false)
    private String customField08;
    
    @Column(nullable=false)
    private String customField09;
    
    @Column(nullable=false)
    private String customField10;
    
    @Column(nullable=false)
    private long host;
    
    @Column(nullable=false)
    private long company;
    
    @Column(nullable=false)
    private boolean active;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne()
    @JoinColumn(name="host",referencedColumnName="id",insertable=false,updatable=false)
    private Host objHost;
    
    @JsonIgnore
    @ManyToOne()
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @OneToMany(mappedBy="objAppointment",cascade=CascadeType.ALL)
    private List<AppointmentAttachment> listAppointmentAttachments;
    
    /* Constructor */
    
    /* Methods */
    public String getCode(){
        //return Long.toHexString(id);
        return id+"";
    }
    
    public Date creationDate2Date(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(creationDate,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
    
    public Date appointmentDate2Date(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(appointmentDate,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
}
