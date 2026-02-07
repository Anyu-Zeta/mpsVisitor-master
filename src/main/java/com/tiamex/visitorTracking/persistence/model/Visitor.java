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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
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
@Table(name="visitor")
public class Visitor implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String name;
    
    @Column(nullable=false)
    private String cellPhone;
    
    @Column(nullable=false)
    private String email;
    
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
    private long company;
    
    @Column(nullable=false)
    private boolean active;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
}
