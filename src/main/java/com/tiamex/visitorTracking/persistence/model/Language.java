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
@Table(name="language")
public class Language implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String initials;
    
    @Column(nullable=false)
    private String name;
    
    /* Relations */
    @JsonIgnore
    @OneToMany(mappedBy="objLanguages",cascade=CascadeType.ALL)
    private List<Company> listCompanys;
    
    @JsonIgnore
    @OneToMany(mappedBy="objLanguage",cascade=CascadeType.ALL)
    private List<User> listUsers;
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
}
