package com.tiamex.visitorTracking.ws;

import com.tiamex.visitorTracking.persistence.model.State;
import com.tiamex.visitorTracking.persistence.repository.RepositoryState;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author fenriv
 */
@RestController
public class WebServiceState {
    
    @Autowired
    RepositoryState rep;
    
    @GetMapping(path = "/state/getByCountry/{country}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<State> getByCountry(@PathVariable long country) {
        
        
        
        List<State> list = rep.getByCountry(country);
        return list;
    }
    
    @GetMapping(path = "/state/getByCountry/{country}/{name}", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<State> getByCountry(@PathVariable long country, @PathVariable String name) {
        
        List<State> list = rep.getByCountryAndNameLike(country, name+"%");
        return list;
    }
    
    @GetMapping(path = "/state/getByName/{name}/", produces = {MediaType.APPLICATION_JSON_UTF8_VALUE})
    public List<State> getByName(@PathVariable String name) {

        List<State> list = rep.getByNameLike(name+"%");
        return list;
    }
    
}
