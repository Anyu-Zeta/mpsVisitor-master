package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.mailer.MailerBase;
import com.tiamex.visitorTracking.persistence.model.Credential;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCredential;
import com.tiamex.visitorTracking.view.utils.Element;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCredential extends Controller<Credential,RepositoryCredential>{
    
    @Override
    protected boolean validate(Credential obj)throws Exception{
        try{
            if(obj.getHost()<=0){throw new Exception("credential.notValidHost");}
            if(obj.getName().isEmpty()){throw new Exception("credential.notEmptyName");}
            //if(obj.getEmail().isEmpty()){throw new Exception("credential.notEmptyEmail");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerCredential.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Credential save(Credential newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){
                    Credential obj = getRepository().save(newer);
                    return obj;
                }
                
                Credential original = getRepository().findById(newer.getId()).get();
                    if(original == null){return getRepository().save(newer);}
                    original.setActive(newer.isActive());
                    original.setEmail(newer.getEmail());
                    original.setModificationDate(newer.getModificationDate());
                    original.setName(newer.getName());
                    original.setTelephone(newer.getTelephone());
                    original.setValidityEndDate(newer.getValidityEndDate());
                    original.setValidityStartDate(newer.getValidityStartDate());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerCredential.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean setActive(Credential credential,boolean active){
        try{
            Credential objCredential = getRepository().getOne(credential.getId());
                objCredential.setActive(active);
            getRepository().save(objCredential);
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean sendCredential(Credential credential,String timeZone) throws Exception{
        try{
            Credential objCredential = getRepository().findById(credential.getId()).get();
            MailerBase mailer = new MailerBase(objCredential.getObjHost().getObjCompany().getListCompanyMailings().get(0),Element.getUI());
            return mailer.sendCredentialMessage(objCredential,timeZone);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
