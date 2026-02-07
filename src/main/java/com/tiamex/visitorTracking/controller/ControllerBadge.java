package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.persistence.repository.RepositoryBadge;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerBadge extends Controller<Badge,RepositoryBadge>{
    
    @Override
    protected boolean validate(Badge obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("badge.notValidCompany");}
            if(obj.getName().isEmpty()){throw new Exception("badge.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerBadge.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Badge save(Badge newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Badge original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setActive(newer.isActive());
                original.setAvailable(newer.isAvailable());
                original.setName(newer.getName());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerBadge.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
