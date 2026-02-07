package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.CheckPoint;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCheckPoint;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCheckPoint extends Controller<CheckPoint,RepositoryCheckPoint>{
    
    @Override
    protected boolean validate(CheckPoint obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("checkPoint.notValidCompany");}
            if(obj.getName().isEmpty()){throw new Exception("checkPoint.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public CheckPoint save(CheckPoint newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CheckPoint original = getRepository().findById(newer.getId()).get();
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
