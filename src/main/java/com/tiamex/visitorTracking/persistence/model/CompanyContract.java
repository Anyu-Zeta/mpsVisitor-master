package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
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
@Table(name="companyContract")
public class CompanyContract implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false) private long company;
    @Column(nullable=false) private long contractType;
    @Column(nullable=false) private LocalDateTime contractStartDate;
    @Column(nullable=false) private LocalDateTime contractEndDate;
    @Column(nullable=false) private long contractGracePeriod;
    @Column(nullable=false) private boolean active;
    
    /* Distributos information*/
    @Column(nullable=false) private String distributorName;
    @Column(nullable=false) private String distributorCountry;
    @Column(nullable=false) private String distributorState;
    @Column(nullable=false) private String distributorCity;
    @Column(nullable=false) private String distributorAddress;
    @Column(nullable=false) private String distributorEmail;
    @Column(nullable=false) private String distributorPhone;
    
    /* Seller information*/
    @Column(nullable=false) private String sellerFirstName;
    @Column(nullable=false) private String sellerLastName;
    @Column(nullable=false) private String sellerPhone;
    @Column(nullable=false) private String sellerEmail;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="company",referencedColumnName="id",insertable=false,updatable=false)
    private Company objCompany;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="contractType",referencedColumnName="id",insertable=false,updatable=false)
    private ContractType objContractType;
    
    @JsonIgnore
    @OneToMany(mappedBy="objCompanyContract",cascade=CascadeType.ALL)
    private List<CompanyContractNote> listCompanyContractNotes;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return ""+id;}
    
    public Date getContractStartDate(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(contractStartDate,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
    
    public Date getContractEndDate(String timeZone){
        try{
            return Utils.toDate(Utils.getLocalDateTimeUniversalZone(contractEndDate,Utils.UNIVERSAL,timeZone));
        }catch(Exception ex){
            return null;
        }
    }
    
    public long getContractLeftDays(){
        LocalDateTime today = Utils.getDateUniversal();
        long days = (Duration.between(today,contractEndDate).getSeconds()/(60*60*24));
        return days;
    }
}
