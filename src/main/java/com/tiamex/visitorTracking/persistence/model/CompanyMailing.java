package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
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
@Table(name="companyMailing")
public class CompanyMailing implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String user;
    
    @Column(nullable=false)
    private String password;
    
    @Column(nullable=false)
    private String host;
    
    @Column(nullable=false)
    private int port;
    
    @Column(nullable=false)
    private boolean auth;
    
    @Column(nullable=false)
    private boolean starttls;
    
    @Column(nullable=false)
    private String mailVisitSubject;
    
    @Column(nullable=false,columnDefinition="text")
    private String mailVisitMessage;
    
    @Column(nullable=false)
    private String mailAppointmentSubject;
    
    @Column(nullable=false,columnDefinition="text")
    private String mailAppointmentMessage;
    
    @Column(nullable=false)
    private long company;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    /* Constructor */
    
    /* Methods */
    
}
