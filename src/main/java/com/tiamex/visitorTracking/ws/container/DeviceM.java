/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tiamex.visitorTracking.ws.container;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author FenriV
 */
@Setter
@Getter
@JsonIgnoreProperties("inspection")
@NoArgsConstructor
public class DeviceM implements Serializable{
    
    private long id;
    
    private String name;
    
    private String location;
    
    private boolean active;
    
    private boolean assigned;
    
    private String deviceId;
    
    private String manufacturer;
    
    private String model;
    
    private String deviceCode;
    
    private long company;
    
    private String companyName;
}
