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
@Table(name="host")
public class Host implements Serializable{
    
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
    private String password;
    
    @Column(nullable=false)
    private long language;
    
    @Column(nullable=false)
    private long company;
    
    @Column(nullable=false)
    private long location;
    
    @Column(nullable=false)
    private boolean active;
    
    @Column(nullable=false)
    private boolean acceptEULA;
    
    @Column(nullable=false)
    private boolean changePassword;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="language",referencedColumnName="id",insertable=false,updatable=false)
    private Language objLanguage;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="location",referencedColumnName="id",insertable=false,updatable=false)
    private Location objLocation;
    
    @JsonIgnore
    @OneToMany(mappedBy="objHost",cascade=CascadeType.ALL)
    private List<HostAccessLog> listHostAccessLogs;
    
    @JsonIgnore
    @OneToMany(mappedBy="objHost",cascade=CascadeType.ALL)
    private List<Appointment> listAppointments;
    
    @JsonIgnore
    @OneToMany(mappedBy="objHost",cascade=CascadeType.ALL)
    private List<Credential> listCredentials;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
}
