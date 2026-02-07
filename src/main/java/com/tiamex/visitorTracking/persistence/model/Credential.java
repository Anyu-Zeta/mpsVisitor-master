package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name="credential")
public class Credential implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false) private long host;
    @Column(nullable=false) private String name;
    @Column(nullable=false) private String email;
    @Column(nullable=false) private String telephone;
    @Column(nullable=false) private LocalDateTime validityStartDate;
    @Column(nullable=false) private LocalDateTime validityEndDate;
    @Column(nullable=false) private LocalDateTime creationDate;
    @Column(nullable=false) private LocalDateTime modificationDate;
    @Column(nullable=false) private boolean active;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="host",referencedColumnName="id",insertable=false,updatable=false)
    private Host objHost;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
    @JsonIgnore
    public LocalDateTime getValidityStartDate(String timeZone){
        return Utils.getLocalDateTimeUniversalZone(validityStartDate,Utils.UNIVERSAL,timeZone);
    }
    
    @JsonIgnore
    public LocalDateTime getValidityEndDate(String timeZone){
        return Utils.getLocalDateTimeUniversalZone(validityEndDate,Utils.UNIVERSAL,timeZone);
    }
    
    @JsonIgnore
    public LocalDateTime getCreationDate(String timeZone){
        return Utils.getLocalDateTimeUniversalZone(creationDate,Utils.UNIVERSAL,timeZone);
    }
    
    @JsonIgnore
    public LocalDateTime getModificationDate(String timeZone){
        return Utils.getLocalDateTimeUniversalZone(modificationDate,Utils.UNIVERSAL,timeZone);
    }
    
    public boolean isValid(){
        LocalDateTime today = Utils.getUniversalTimeZone();
        return active && today.isBefore(validityEndDate);
    }
    
    public long getLocation(){
        return objHost.getLocation();
    }
    
}
