package com.tiamex.visitorTracking.ws.container;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@JsonIgnoreProperties("inspection")
@NoArgsConstructor
public class AccessData {
    
    private String badge;
    private String checkIn;
    private String hostLocation;
    private String hostName;
    private String subject;
    private String visitorName;
}