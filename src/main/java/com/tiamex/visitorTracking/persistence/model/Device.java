package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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
@Table(name="device")
public class Device implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String name;
    
    @Column(nullable=false)
    private String location;
    
    @Column(nullable=false)
    private boolean active;
    
    @Column(nullable=false)
    private boolean assigned;
    
    @Column(nullable=false)
    private String deviceId;
    
    @Column(nullable=false)
    private String manufacturer;
    
    @Column(nullable=false)
    private String model;
    
    @Column(nullable=false)
    private String deviceCode;
    
    @Column(nullable=false)
    private long company;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @OneToMany(mappedBy="objDevice",cascade=CascadeType.ALL)
    private List<AccessLog> listAccessLogs;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
}
