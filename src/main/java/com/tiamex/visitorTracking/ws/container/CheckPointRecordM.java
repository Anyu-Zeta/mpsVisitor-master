package com.tiamex.visitorTracking.ws.container;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@JsonIgnoreProperties("inspection")
@NoArgsConstructor
public class CheckPointRecordM{
    private long id;
    private long checkDate;
    private long company;
    private long device;
    private long checkPoint;
    private String lat;
    private String lon;
}
