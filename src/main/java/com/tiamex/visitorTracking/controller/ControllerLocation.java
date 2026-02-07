package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Location;
import com.tiamex.visitorTracking.persistence.repository.RepositoryLocation;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerLocation extends Controller<Location,RepositoryLocation>{
    
    @Override
    protected boolean validate(Location obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("location.notValidCompany");}
            if(obj.getName().isEmpty()){throw new Exception("location.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Location save(Location newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Location original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setDescription(newer.getDescription());
                original.setName(newer.getName());
                original.setActive(newer.isActive());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
