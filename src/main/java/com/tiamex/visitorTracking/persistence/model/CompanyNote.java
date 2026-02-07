package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.Serializable;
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

/** @author cerimice **/

@Setter
@Getter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
@Entity
@Table(name="companyNote")
public class CompanyNote implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false) private long user;
    @Column(nullable=false) private long company;
    @Column(nullable=false) private LocalDateTime date;
    @Column(nullable=false,columnDefinition="text") private String note;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="user",referencedColumnName="id",insertable=false,updatable=false)
    private User objUser;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return ""+id;}
    
    public Date getDate(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(date,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
}
