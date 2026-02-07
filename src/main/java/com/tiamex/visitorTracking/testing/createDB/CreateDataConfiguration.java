package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerConfiguration;
import com.tiamex.visitorTracking.persistence.model.Configuration;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataConfiguration{
    @Autowired ControllerConfiguration controller;
    
    public boolean createDataTable() throws Exception{
        try{
            if(controller.getRepository().findById(1l).isPresent()){return false;}
            Configuration obj = new Configuration();
                obj.setPassword("Cerimice1");
                obj.setProduction(false);
                obj.setUser("cerimice@gmail.com");
            controller.save(obj);
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataConfiguration.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
