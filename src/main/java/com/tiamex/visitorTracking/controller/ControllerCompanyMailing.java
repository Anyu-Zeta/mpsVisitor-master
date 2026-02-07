package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompanyMailing;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCompanyMailing extends Controller<CompanyMailing,RepositoryCompanyMailing>{
    
    @Override
    protected boolean validate(CompanyMailing obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("companyMailing.notValidCompany");}
            if(obj.getHost().isEmpty()){throw new Exception("companyMailing.notEmptyHost");}
            if(obj.getMailAppointmentMessage().isEmpty()){throw new Exception("companyMailing.notEmptyMailAppointmentMessage");}
            if(obj.getMailAppointmentSubject().isEmpty()){throw new Exception("companyMailing.notEmptyMailAppointmentSubject");}
            if(obj.getMailVisitMessage().isEmpty()){throw new Exception("companyMailing.notEmptyMailVisitMessage");}
            if(obj.getMailVisitSubject().isEmpty()){throw new Exception("companyMailing.notEmptyMailVisitSubject");}
            if(obj.getPort()<=0){throw new Exception("companyMailing.notValidPort");}
            if(obj.getUser().isEmpty()){throw new Exception("companyMailing.notEmptyUser");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public CompanyMailing save(CompanyMailing newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CompanyMailing original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setAuth(newer.isAuth());
                original.setHost(newer.getHost());
                original.setMailAppointmentMessage(newer.getMailAppointmentMessage());
                original.setMailAppointmentSubject(newer.getMailAppointmentSubject());
                original.setMailVisitMessage(newer.getMailVisitMessage());
                original.setMailVisitSubject(newer.getMailVisitSubject());
                original.setPassword(newer.getPassword());
                original.setPort(newer.getPort());
                original.setStarttls(newer.isStarttls());
                original.setUser(newer.getUser());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
