package com.tiamex.visitorTracking.controller;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;
import com.tiamex.visitorTracking.persistence.model.CheckPointRecord;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCheckPointRecord;

@Component
public class ControllerCheckPointRecord extends Controller<CheckPointRecord,RepositoryCheckPointRecord>{
    
    @Override
    protected boolean validate(CheckPointRecord obj)throws Exception{
        try{
            /*if(obj.getCompany()<=0){throw new Exception("checkPoint.notValidCompany");}
            if(obj.getName().isEmpty()){throw new Exception("checkPoint.notEmptyName");}*/
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override
    public CheckPointRecord save(CheckPointRecord newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CheckPointRecord original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setCheckDate(newer.getCheckDate());
                original.setCheckPoint(newer.getCheckPoint());
                original.setCompany(newer.getCompany());
                original.setDevice(newer.getDevice());
                original.setLat(newer.getLat());
                original.setLon(newer.getLon());
                
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
