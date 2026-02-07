package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Country;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCountry;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCountry extends Controller<Country,RepositoryCountry>{
    
    @Override
    protected boolean validate(Country obj)throws Exception{
        try{
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerCountry.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Country save(Country newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Country original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setCode(newer.getCode());
                original.setInitials(newer.getInitials());
                original.setNameEnUsa(newer.getNameEnUsa());
                original.setNameEsLat(newer.getNameEsLat());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerCountry.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
