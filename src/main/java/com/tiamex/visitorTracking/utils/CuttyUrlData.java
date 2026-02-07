package com.tiamex.visitorTracking.utils;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** @author cerimice **/

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
public class CuttyUrlData{
    private CuttyUrl url;
}


@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties("inspection")
class CuttyUrl{
    
    private int status;
    private String fullLink;
    private String date;
    private String shortLink;
    private String title;
}
