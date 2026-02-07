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
@Table(name="userGroup")
public class UserGroup implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private String name;
    
    /* Relations */
    @JsonIgnore
    @OneToMany(mappedBy="objUserGroup",cascade=CascadeType.ALL)
    private List<User> listUsers;
    
    
    /* Constructor */
    
    /* Methods */
    @Override public String toString(){return name;}
    
    public boolean isRootUser(){return id==1;}
    public boolean isAdministrator(){return id==2;}
    public boolean isDealer(){return id==3;}
    public boolean isUser(){return id==4;}
    
}
