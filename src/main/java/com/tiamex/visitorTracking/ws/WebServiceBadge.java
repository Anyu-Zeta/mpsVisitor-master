package com.tiamex.visitorTracking.ws;

import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.repository.RepositoryBadge;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class WebServiceBadge {
    
    @Autowired
    RepositoryBadge rep;
    
    @Autowired
    RepositoryCompany repCompany;
    
    @GetMapping(path = "/Badge/getByCompany/Available/{company}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<Badge> getAvailableByCompany(@PathVariable long company) {
        
        List<Badge> list = rep.getAvailableByCompany(company);
        Company objCompany = repCompany.getOne(company);
        
        if (list.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        }
        
        return list;
    }
    
    @GetMapping(path = "/Badge/getByCompany/Unavailable/{company}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<Badge> getUnavailableByCompany(@PathVariable long company) {
        
        List<Badge> list = rep.getUnavailableByCompany(company);
        Company objCompany = repCompany.getOne(company);
        
        if (list.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record Not Found in the database");
        }
        
        return list;
    }
}
