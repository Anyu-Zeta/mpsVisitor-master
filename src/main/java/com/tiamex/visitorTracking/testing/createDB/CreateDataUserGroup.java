package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerUserGroup;
import com.tiamex.visitorTracking.persistence.model.UserGroup;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataUserGroup{
    @Autowired ControllerUserGroup controller;
    
    public boolean createDataTable() throws Exception{
        try{
            UserGroup obj = new UserGroup();
                obj.setName("Root");
            controller.save(obj);
            
            obj = new UserGroup();
                obj.setName("Administrator");
            controller.save(obj);
            
            obj = new UserGroup();
                obj.setName("Supervisor");
            controller.save(obj);
            
            obj = new UserGroup();
                obj.setName("User");
            controller.save(obj);
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataUserGroup.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
