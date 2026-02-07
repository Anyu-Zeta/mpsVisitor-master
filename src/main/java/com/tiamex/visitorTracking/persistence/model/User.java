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
@Table(name="user")
public class User implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String name;
    
    @Column(nullable=false)
    private String nickname;
    
    @Column(nullable=false,unique=true)
    private String email;
    
    @Column(nullable=false)
    private String cellPhone;
    
    @Column(nullable=false)
    private String password;
    
    @Column(nullable=false)
    private boolean acceptEULA;
    
    @Column(nullable=false)
    private boolean changePassword;
    
    @Column(nullable=false)
    private boolean active;
    
    @Column(nullable=false)
    private long userGroup;
    
    @Column(nullable=false)
    private long language;
    
    @Column(nullable=false)
    private long company;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="userGroup",referencedColumnName="id",insertable=false,updatable=false)
    private UserGroup objUserGroup;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="language",referencedColumnName="id",insertable=false,updatable=false)
    private Language objLanguage;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @OneToMany(mappedBy="objUser",cascade=CascadeType.ALL)
    private List<UserAccessLog> listUserAccessLogs;
    
    @JsonIgnore
    @OneToMany(mappedBy="objUser",cascade=CascadeType.ALL)
    private List<UserAcceptEula> listUserAcceptEulas;
    
    @JsonIgnore
    @OneToMany(mappedBy="objUser",cascade=CascadeType.ALL)
    private List<CompanyNote> listCompanyNotes;
    
    @JsonIgnore
    @OneToMany(mappedBy="objUser",cascade=CascadeType.ALL)
    private List<BlackList> listBlackLists;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
}
