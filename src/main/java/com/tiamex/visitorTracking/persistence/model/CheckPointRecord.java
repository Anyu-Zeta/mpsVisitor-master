package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.utils.Utils;
import java.time.LocalDateTime;
import java.util.Date;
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

@Setter
@Getter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
@Entity
@Table(name="checkPointRecord")
public class CheckPointRecord {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private LocalDateTime checkDate;
    
    @Column(nullable=false)
    private long company;
    
    @Column(nullable=false)
    private long device;
    
    @Column(nullable=false)
    private long checkPoint;
    
    @Column(nullable=false)
    private String lat;
    
    @Column(nullable=false)
    private String lon;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="device",referencedColumnName="id",insertable=false,updatable=false)
    private Device objDevice;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="checkPoint",referencedColumnName="id",insertable=false,updatable=false)
    private CheckPoint objCheckPoint;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return objCheckPoint.getName();}
    
    public Date getCheckDate(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(checkDate,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
}
