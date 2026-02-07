package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@Table(name="companyContractNote")
public class CompanyContractNote implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false) private long user;
    @Column(nullable=false) private long companyContract;
    @Column(nullable=false) private LocalDateTime date;
    @Column(nullable=false,columnDefinition="text") private String note;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="user",referencedColumnName="id",insertable=false,updatable=false)
    private User objUser;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="companyContract",referencedColumnName="id",insertable=false,updatable=false)
    private CompanyContract objCompanyContract;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return ""+id;}
    
}
