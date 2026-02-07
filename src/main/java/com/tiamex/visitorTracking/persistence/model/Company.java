package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;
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
import javax.persistence.OrderBy;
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
@Table(name="company")
public class Company implements Serializable{
    
    public final static int INACTIVE = 1;
    public final static int INACTIVE_SOON = 2;
    public final static int ACTIVE = 3;
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    /*Section company information*/
    @Column(nullable=false)
    private String companyName;
    
    @Column(nullable=false)
    private long companyCountryCode;
    
    @Column(nullable=false)
    private String companyCountry;
    
    @Column(nullable=false)
    private String companyState;
    
    @Column(nullable=false)
    private String companyCity;
    
    @Column(nullable=false,columnDefinition="text")
    private String companyAddress;
    
    @Column(nullable=false)
    private String companyZipCode;
    
    @Column(nullable=false)
    private String companyPhone;
    
    @Column(nullable=false)
    private String companyWebsite;
    
    @Column(nullable=false)
    private long companyLanguage;
    
    /*Section company Contact*/
    @Column(nullable=false)
    private String contactFirstName;
    
    @Column(nullable=false)
    private String contactLastName;
    
    @Column(nullable=false)
    private String contactCountry;
    
    @Column(nullable=false)
    private String contactState;
    
    @Column(nullable=false)
    private String contactCity;
    
    @Column(nullable=false,columnDefinition="text")
    private String contactAdress;
    
    @Column(nullable=false)
    private String contactZipCode;
    
    @Column(nullable=false)
    private String contactPhone;
    
    @Column(nullable=false)
    private String contactMovilPhone;
    
    @Column(nullable=false)
    private String contactEmail;
    
    @Column(nullable=false,columnDefinition="text")
    private String contactNote;
    
    @Column(nullable=false)
    private boolean active;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="companyLanguage",referencedColumnName="id",insertable=false,updatable=false)
    private Language objLanguages;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<User> listUsers;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<Location> listLocations;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<Visitor> listVisitors;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<Device> listDevices;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<CompanyCustomfieldVisitor> listCompanyCustomFieldVisitors;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<CompanyCustomfield> listCompanyCustomfieldAccessLogs;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<CompanyMailing> listCompanyMailings;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<CompanyMessageSMS> listCompanyMessageSMSs;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<Appointment> listAppointments;
    
    @JsonIgnore
    @OrderBy("active,contractEndDate DESC")
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<CompanyContract> listCompanyContracts;
    
    @JsonIgnore
    @OrderBy("date DESC")
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<CompanyNote> listCompanyNotes;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompany",cascade=CascadeType.ALL)
    private List<BlackList> listBlackLists;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return companyName;}
    
    public String getContactFullName(){
        return getContactFirstName()+" "+getContactLastName();
    }
    
    public long getContractLeftDays(){
        if(listCompanyContracts.isEmpty()){return 0;}
        return listCompanyContracts.get(0).getContractLeftDays();
    }
    
    public ContractType getContractType(){
        if(listCompanyContracts.isEmpty()){return new ContractType();}
        return listCompanyContracts.get(0).getObjContractType();
    }
    
    public Date getContractStartDate(){
        try{
            if(listCompanyContracts.isEmpty()){return null;}
            return Utils.toDate(listCompanyContracts.get(0).getContractStartDate());
        }catch(ParseException ex){
            return null;
        }
    }
    
    public Date getContractEndDate(){
        try{
            if(listCompanyContracts.isEmpty()){return null;}
            return Utils.toDate(listCompanyContracts.get(0).getContractEndDate());
        }catch(ParseException ex){return null;}
    }
    
    public boolean getStatusCompany(){
        if(!active){return false;}
        if(getContractLeftDays() <= 0){return false;}
        return true;
    }
}
