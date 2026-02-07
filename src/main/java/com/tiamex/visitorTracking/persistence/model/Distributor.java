package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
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
@Table(name="distributor")
public class Distributor implements Serializable{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    /* Distributor Data*/
    @Column(nullable=false)
    private String distributorName;
    
    @Column(nullable=false)
    private String distributorCountry;
    
    @Column(nullable=false)
    private String distributorState;
    
    @Column(nullable=false)
    private String distributorCity;
    
    @Column(nullable=false)
    private String distributorAddress;
    
    @Column(nullable=false)
    private String distributorEmail;
    
    @Column(nullable=false)
    private String distributorPhone;
    
    /* SellerData*/
    @Column(nullable=false)
    private String sellerFirstName;
    
    @Column(nullable=false)
    private String sellerLastName;
    
    @Column(nullable=false)
    private String sellerPhone;
    
    @Column(nullable=false)
    private String sellerEmail;
    
    @Column(nullable=false)
    private boolean active;
    
    /* Relaciones */
    
    /* Metodos */
    @Override
    public String toString(){return distributorName;}
    public String getSellerFullName(){return sellerFirstName+" "+sellerLastName;}
}
