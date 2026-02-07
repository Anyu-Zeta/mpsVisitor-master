package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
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
@Table(name="accessLog")
public class AccessLog implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private LocalDateTime checkIn;
    
    @Column(nullable=true)
    private LocalDateTime checkOut;
    
    @Column(nullable=false)
    private String subject;
    
    /* Host data */
    
    @Column(nullable=false)
    private long hostId;
    
    @Column(nullable=false)
    private String hostName;
    
    @Column(nullable=false)
    private String hostLocation;
    
    /* Visitor data*/
    @Column(nullable=false)
    private long visitorId;
    
    @Column(nullable=false)
    private String visitorName;
    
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
    private long device;
    
    @Column(nullable=false)
    private long badge;
    
    @Column(nullable=false)
    private long company;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="device",referencedColumnName="id",insertable=false,updatable=false)
    private Device objDevice;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="badge",referencedColumnName="id",insertable=false,updatable=false)
    private Badge objBadge;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @OneToMany(mappedBy="objAccessLog")
    private List<AccessLogAttachment> listAccessLogAttachments;
    
    /* Constructor */
    
    /* Methods */
    public LocalDateTime getCheckIn(String timeZone){
        try{
            return Utils.getLocalDateTimeUniversalZone(checkIn,Utils.UNIVERSAL,timeZone);
        }catch(Exception ex){
            return null;
        }
    }
    
    public Date getCheckInDate(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(checkIn,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
    
    public LocalDateTime getCheckOut(String timeZone){
        try{
            return Utils.getLocalDateTimeUniversalZone(checkOut,Utils.UNIVERSAL,timeZone);
        }catch(Exception ex){
            return null;
        }
    }
    
    public Date getCheckOutDate(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(checkOut,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
    
    public String getCode(){
        return Long.toHexString(id);
    }
}
