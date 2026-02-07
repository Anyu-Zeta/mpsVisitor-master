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

/*
@author cerimice
@Company Tiamex
*/

@Setter
@Getter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
@Entity
@Table(name="companyMessageSMS")
public class CompanyMessageSMS implements Serializable{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(name="company",nullable=false)
    private long company;
    
    @Column(name="account",nullable=false)
    private String account;
    
    @Column(name="authToken",nullable=false)
    private String authToken;
    
    @Column(name="phone",nullable=false)
    private String phone;
    
    @Column(name="appointmentMessage",nullable=false,columnDefinition="text")
    private String appointmentMessage;
    
    @Column(name="checkInMessage",nullable=false,columnDefinition="text")
    private String checkInMessage;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    /* Constructor */
    
    /* Methods */
    
}
