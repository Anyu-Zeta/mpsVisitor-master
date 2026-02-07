package com.tiamex.visitorTracking.persistence.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name="appointmentAttachment")
public class AppointmentAttachment implements Serializable{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    
    @Column(nullable=false)
    private LocalDateTime date;
    
    @Column(nullable=false,columnDefinition="text")
    private String description;
    
    @Column(nullable=false)
    private long appointment;
    
    @Column(nullable=false)
    private String fileExtension;
    
    @Column(nullable=false)
    private String mimeType;
    
    @Column(nullable=false)
    private String fileName;
    
    /* Relations */
    @JsonIgnore
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="appointment",referencedColumnName="id",insertable=false,updatable=false)
    private Appointment objAppointment;
    
    /* Constructor */
    
    /* Methods */
}
