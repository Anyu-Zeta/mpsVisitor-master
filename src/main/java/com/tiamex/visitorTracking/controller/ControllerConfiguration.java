package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Configuration;
import com.tiamex.visitorTracking.persistence.repository.RepositoryConfiguration;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerConfiguration extends Controller<Configuration,RepositoryConfiguration>{
    
    @Autowired private RepositoryCompany repositoryCompany;
    
    @Override
    protected boolean validate(Configuration obj)throws Exception{
        try{
            if(obj.getPassword().isEmpty()){throw new Exception("configuration.notEmptyPassword");}
            if(obj.getUser().isEmpty()){throw new Exception("configuration.notEmptyUser");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Configuration save(Configuration newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Configuration original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setUser(newer.getUser());
                original.setPassword(newer.getPassword());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
