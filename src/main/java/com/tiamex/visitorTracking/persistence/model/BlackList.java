package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonFormat;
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
@Table(name="blackList")
public class BlackList implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
    @Column(nullable=false)
    private LocalDateTime creationDate;
    
    @Column(nullable=false)
    private long user;
    
    @Column(nullable=false)
    private String name;
    
    @Column(nullable=false, columnDefinition="text")
    private String observation;
    
    @Column(nullable=false)
    private long company;
    
    @Column(nullable=false)
    private boolean active;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="user",referencedColumnName="id",insertable=false,updatable=false)
    private User objUser;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
}
