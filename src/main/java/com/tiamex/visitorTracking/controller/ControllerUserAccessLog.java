package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.UserAccessLog;
import com.tiamex.visitorTracking.persistence.repository.RepositoryUserAccessLog;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerUserAccessLog extends Controller<UserAccessLog,RepositoryUserAccessLog>{
    
    @Override
    protected boolean validate(UserAccessLog obj)throws Exception{
        try{
            if(obj.getBrowserApplication().isEmpty()){throw new Exception("userAccessLog.notEmptyBrowserApplication");}
            if(obj.getBrowserVersion().isEmpty()){throw new Exception("userAccessLog.notEmptyBrowserVersion");}
            if(obj.getIp().isEmpty()){throw new Exception("userAccessLog.notEmptyIp");}
            if(obj.getTimeZoneId().isEmpty()){throw new Exception("userAccessLog.notEmptyTimeZoneId");}
            if(obj.getUser()<=0){throw new Exception("userAccessLog.notValidUser");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public UserAccessLog save(UserAccessLog newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                UserAccessLog original = getRepository().findById(newer.getId()).get();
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
