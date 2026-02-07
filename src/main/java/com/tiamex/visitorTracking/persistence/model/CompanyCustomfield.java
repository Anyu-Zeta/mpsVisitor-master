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
@Table(name="companyCustomfieldAccessLog")
public class CompanyCustomfield implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private boolean activeUseBadges;
    
    /* Active custom fields*/
    @Column(nullable=false)
    private boolean activeCustomfield01;
    
    @Column(nullable=false)
    private boolean activeCustomfield02;
    
    @Column(nullable=false)
    private boolean activeCustomfield03;
    
    @Column(nullable=false)
    private boolean activeCustomfield04;
    
    @Column(nullable=false)
    private boolean activeCustomfield05;
    
    @Column(nullable=false)
    private boolean activeCustomfield06;
    
    @Column(nullable=false)
    private boolean activeCustomfield07;
    
    @Column(nullable=false)
    private boolean activeCustomfield08;
    
    @Column(nullable=false)
    private boolean activeCustomfield09;
    
    @Column(nullable=false)
    private boolean activeCustomfield10;
    
    /* Required custom fields*/
    @Column(nullable=false)
    private boolean requieredCustomfield01;
    
    @Column(nullable=false)
    private boolean requieredCustomfield02;
    
    @Column(nullable=false)
    private boolean requieredCustomfield03;
    
    @Column(nullable=false)
    private boolean requieredCustomfield04;
    
    @Column(nullable=false)
    private boolean requieredCustomfield05;
    
    @Column(nullable=false)
    private boolean requieredCustomfield06;
    
    @Column(nullable=false)
    private boolean requieredCustomfield07;
    
    @Column(nullable=false)
    private boolean requieredCustomfield08;
    
    @Column(nullable=false)
    private boolean requieredCustomfield09;
    
    @Column(nullable=false)
    private boolean requieredCustomfield10;
    
    /* Name custom fields*/
    
    @Column(nullable=false)
    private String nameCustomfield01;
    
    @Column(nullable=false)
    private String nameCustomfield02;
    
    @Column(nullable=false)
    private String nameCustomfield03;
    
    @Column(nullable=false)
    private String nameCustomfield04;
    
    @Column(nullable=false)
    private String nameCustomfield05;
    
    @Column(nullable=false)
    private String nameCustomfield06;
    
    @Column(nullable=false)
    private String nameCustomfield07;
    
    @Column(nullable=false)
    private String nameCustomfield08;
    
    @Column(nullable=false)
    private String nameCustomfield09;
    
    @Column(nullable=false)
    private String nameCustomfield10;
    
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
