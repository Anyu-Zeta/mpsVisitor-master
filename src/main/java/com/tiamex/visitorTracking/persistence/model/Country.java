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
@Table(name="country")
public class Country implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String nameEsLat;
    
    @Column(nullable=false)
    private String nameEnUsa;
    
    @Column(nullable=false)
    private String initials;
    
    @Column(nullable=false)
    private long code;
    
    /* Relations */
    @JsonIgnore
    @OneToMany(mappedBy="objCountry",cascade=CascadeType.ALL)
    private List<State> listStates;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return nameEnUsa;}
    
    public String getName(long language){
        String name = "";
        switch((int)language){
            case 1: name = nameEsLat; break;
            case 2: name = nameEnUsa; break;
            default: name = nameEnUsa; break;
        }
        return name;
    }
    
}
