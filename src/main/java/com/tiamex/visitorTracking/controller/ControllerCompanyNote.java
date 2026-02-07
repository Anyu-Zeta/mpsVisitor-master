package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.CompanyNote;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompanyNote;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCompanyNote extends Controller<CompanyNote,RepositoryCompanyNote>{
    
    @Override
    protected boolean validate(CompanyNote obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("companyNote.notValidCompany");}
            if(obj.getNote().isEmpty()){throw new Exception("companyNote.notEmptyNote");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerCompanyNote.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public CompanyNote save(CompanyNote newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CompanyNote original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setNote(newer.getNote());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerCompanyNote.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
