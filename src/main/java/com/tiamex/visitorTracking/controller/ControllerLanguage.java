package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Language;
import com.tiamex.visitorTracking.persistence.repository.RepositoryLanguage;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerLanguage extends Controller<Language,RepositoryLanguage>{
    
    @Override
    protected boolean validate(Language obj)throws Exception{
        try{
            if(obj.getInitials().isEmpty()){throw new Exception("language.notEmptyInitials");}
            if(obj.getName().isEmpty()){throw new Exception("language.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Language save(Language newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Language original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setInitials(newer.getInitials());
                original.setName(newer.getName());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
