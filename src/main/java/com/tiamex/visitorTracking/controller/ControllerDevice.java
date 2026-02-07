package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Device;
import com.tiamex.visitorTracking.persistence.repository.RepositoryDevice;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerDevice extends Controller<Device,RepositoryDevice>{
    
    @Override
    protected boolean validate(Device obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("device.notValidCompany");}
            if(obj.getLocation().isEmpty()){throw new Exception("device.notEmptyLocation");}
            if(obj.getName().isEmpty()){throw new Exception("device.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerDevice.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Device save(Device newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Device original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setLocation(newer.getLocation());
                original.setName(newer.getName());
                original.setActive(newer.isActive());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerDevice.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
