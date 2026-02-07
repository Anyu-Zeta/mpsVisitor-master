package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerContractType;
import com.tiamex.visitorTracking.persistence.model.ContractType;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataContractType{
    @Autowired ControllerContractType controller;
    
    public boolean createDataTable() throws Exception{
        try{
            ContractType obj = new ContractType();
                obj.setName("Type 1");
            controller.save(obj);
            
            obj = new ContractType();
                obj.setName("Type 2");
            controller.save(obj);
            
            obj = new ContractType();
                obj.setName("Type 3");
            controller.save(obj);
            
            obj = new ContractType();
                obj.setName("Type 4");
            controller.save(obj);
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataContractType.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
