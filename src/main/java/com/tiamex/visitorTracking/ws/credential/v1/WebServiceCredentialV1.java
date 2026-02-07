/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tiamex.visitorTracking.ws.credential.v1;

import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.model.Credential;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCredential;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

/**
 *
 * @author fenriv
 */

@RestController
public class WebServiceCredentialV1 {
    
    @Autowired
    private RepositoryCredential rep;
    
    
        @GetMapping(path = "/api/v1/credentialws/getByNameLikeOrderByName/{name}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public Credential getByCompany(@PathVariable String name) {

        List<Credential> list = rep.getByNameLikeOrderByName(name);
        Credential obj;
        Date today = new Date();

        if (!list.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Data not found");
        } else{
            obj = list.get(0);
        }
        
        if(!obj.isActive()){
            throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED, "Inactive Credential");
        } else if(!(today.after(convertToDateViaSqlTimestamp(obj.getValidityStartDate())) && today.before(convertToDateViaSqlTimestamp(obj.getValidityEndDate())))){
            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "Credential Expired Date");
        } 

        return obj;
    }
    
    @GetMapping(path = "/api/v1/credentialws/getCredential/{id}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public Credential getCredential(@PathVariable long id) throws Exception{
        
        List<Credential> list = null;
        Date today = new Date();
        Credential obj = null;
        
        list = rep.getByIdOrderById(id);
        
        if(list.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Data not found");
        }else{
            obj = list.get(0);
        }
        
        if(!obj.isValid()){
            throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED, "Inactive Credential");
        }

        return obj;
    }
    
    public Date convertToDateViaSqlTimestamp(LocalDateTime dateToConvert) {
        return java.sql.Timestamp.valueOf(dateToConvert);
    }
}
