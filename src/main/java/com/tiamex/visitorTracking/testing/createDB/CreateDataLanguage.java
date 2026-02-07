package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerLanguage;
import com.tiamex.visitorTracking.persistence.model.Language;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataLanguage{
    @Autowired ControllerLanguage controller;
    
    public boolean createDataTable() throws Exception{
        try{
            Language obj = new Language();
                obj.setInitials("enUSA");
                obj.setName("English USA");
            controller.save(obj);
            
            obj = new Language();
                obj.setInitials("esLAT");
                obj.setName("Español Latino");
            controller.save(obj);
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataLanguage.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
