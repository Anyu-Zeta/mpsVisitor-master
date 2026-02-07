package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.CompanyContractNote;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompanyContractNote;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCompanyContractNote extends Controller<CompanyContractNote,RepositoryCompanyContractNote>{
    
    @Override
    protected boolean validate(CompanyContractNote obj)throws Exception{
        try{
            if(obj.getCompanyContract() == 0){throw new Exception("companyContractNote.notValidCompanyContract");}
            if(obj.getNote().isEmpty()){throw new Exception("companyContractNote.noEmptyNote");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerCompanyContractNote.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public CompanyContractNote save(CompanyContractNote newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CompanyContractNote original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setDate(newer.getDate());
                original.setNote(newer.getNote());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerCompanyContractNote.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
