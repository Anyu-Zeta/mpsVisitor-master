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
@Getter
@Setter
@JsonIgnoreProperties("inspection")
@NoArgsConstructor
public class IdCheckOutData implements Serializable{    
    private long id;
    private String visitor;
    private String host;
}