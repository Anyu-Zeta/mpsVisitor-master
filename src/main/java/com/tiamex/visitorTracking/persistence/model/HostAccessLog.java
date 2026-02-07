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
/** @company tiamex **/

@Setter
@Getter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
@Entity
@Table(name="hostAccessLog")
public class HostAccessLog implements Serializable{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(nullable=false)
    private long id;
    
    @Column(nullable=false)
    private long host;
    
    @Column(nullable=false)
    private LocalDateTime date;
    
    @Column(nullable=false)
    private String ip;
    
    @Column(nullable=false)
    private String browserApplication;
    
    @Column(nullable=false)
    private String browserVersion;
    
    @Column(nullable=false)
    private String timeZoneId;
        
    /* Relaciones */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="host",referencedColumnName="id",insertable=false,updatable=false)
    private Host objHost;
    
    /* Constructores */    
    
    /* Metodos */
    @Override
    public String toString(){return "[host] -> ["+host+"]";}
    
    @JsonIgnore
    public LocalDateTime getDateZoned(String timeZone){
        return Utils.getLocalDateTimeUniversalZone(date,Utils.UNIVERSAL,timeZone);
    }
}