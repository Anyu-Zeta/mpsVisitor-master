package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.UserAcceptEula;
import com.tiamex.visitorTracking.persistence.repository.RepositoryUserAcceptEula;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerUserAcceptEula extends Controller<UserAcceptEula,RepositoryUserAcceptEula>{
    
    @Override
    protected boolean validate(UserAcceptEula obj)throws Exception{
        try{
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public UserAcceptEula save(UserAcceptEula newer) throws Exception{
        try{
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                UserAcceptEula original = getRepository().getOne(newer.getId());
                if(original == null){return getRepository().save(newer);}
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
