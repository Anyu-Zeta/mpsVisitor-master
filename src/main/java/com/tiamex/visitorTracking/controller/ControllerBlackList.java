package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.BlackList;
import com.tiamex.visitorTracking.persistence.repository.RepositoryBlackList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerBlackList extends Controller<BlackList,RepositoryBlackList>{
    
    @Override
    protected boolean validate(BlackList obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("blackList.notValidCompany");}
            if(obj.getUser()<=0){throw new Exception("blackList.notValidUser");}
            if(obj.getName().isEmpty()){throw new Exception("blackList.notEmptyName");}
            if(obj.getObservation().isEmpty()){throw new Exception("blackList.notEmptyObservation");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerBlackList.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public BlackList save(BlackList newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                BlackList original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setName(newer.getName());
                original.setObservation(newer.getObservation());
                original.setActive(newer.isActive());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerBlackList.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
