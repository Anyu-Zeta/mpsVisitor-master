package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerCountry;
import com.tiamex.visitorTracking.controller.ControllerState;
import com.tiamex.visitorTracking.persistence.model.Country;
import com.tiamex.visitorTracking.persistence.model.State;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataState{
    @Autowired ControllerState controller;
    @Autowired ControllerCountry controllerCountry;
    
    public boolean createDataTable() throws Exception{
        try{
            if(controller.getRepository().findById(1l).isPresent()){return false;}
            List<String> list = Files.readAllLines(Paths.get(getClass().getResource("/initialData/state.data").toURI()));
            String dts[];
            for(String cad:list){
                dts = cad.split("%");
                Country objCountry = controllerCountry.getRepository().getOne(Long.parseLong(dts[0]));
                if(objCountry != null){
                    State obj = new State();
                        obj.setCountry(objCountry.getId());
                        obj.setName(dts[1]);
                    controller.save(obj);
                }else{
                    System.out.println(cad);
                }
            }
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataState.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
