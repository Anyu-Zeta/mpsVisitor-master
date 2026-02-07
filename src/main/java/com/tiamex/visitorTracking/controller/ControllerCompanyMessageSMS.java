package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.CompanyMessageSMS;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompanyMessageSMS;
import com.tiamex.visitorTracking.senderSMS.TiamexSMS;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCompanyMessageSMS extends Controller<CompanyMessageSMS,RepositoryCompanyMessageSMS>{
    
    @Override
    protected boolean validate(CompanyMessageSMS obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("companyMessageSMS.notValidCompany");}
            if(obj.getAppointmentMessage().isEmpty()){throw new Exception("companyMessageSMS.notEmptyAppointmentMessage");}
            if(obj.getCheckInMessage().isEmpty()){throw new Exception("companyMessageSMS.notEmptyCheckInMessage");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public CompanyMessageSMS save(CompanyMessageSMS newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CompanyMessageSMS original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setAccount(newer.getAccount());
                original.setAuthToken(newer.getAuthToken());
                original.setPhone(newer.getPhone());
                original.setCheckInMessage(newer.getCheckInMessage());
                original.setAppointmentMessage(newer.getAppointmentMessage());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean sendTestMessage(String phone,String message) throws Exception{
        try{
            return TiamexSMS.getInstance().sendMessage(phone,message);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    
}
