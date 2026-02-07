package com.tiamex.visitorTracking.ws.container;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@JsonIgnoreProperties("inspection")
@NoArgsConstructor
public class AccessLogM {
    
    private long id;
    private long badge;
    private long checkIn;
    private long checkOut;
    private long company;    
    private String customField01;
    private String customField02;
    private String customField03;
    private String customField04;
    private String customField05;
    private String customField06;    
    private String customField07;    
    private String customField08;
    private String customField09;
    private String customField10;
    private long device;
    private long hostId;
    private String hostLocation;
    private String hostName;
    private String subject;
    private long visitorId;
    private String visitorName;
    private String picture;
}
