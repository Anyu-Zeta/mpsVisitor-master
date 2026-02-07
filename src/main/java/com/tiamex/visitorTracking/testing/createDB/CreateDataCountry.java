package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerCountry;
import com.tiamex.visitorTracking.persistence.model.Country;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataCountry{
    @Autowired ControllerCountry controller;
    
    public boolean createDataTable() throws Exception{
        try{
            if(controller.getRepository().findById(1l).isPresent()){return false;}
            List<String> list = Files.readAllLines(Paths.get(getClass().getResource("/initialData/country.data").toURI()));
            String dts[];
            for(String cad:list){
                dts = cad.split("#");
                Country obj = new Country();
                    obj.setCode(Integer.parseInt(dts[0]));
                    obj.setInitials(dts[1]);
                    obj.setNameEnUsa(dts[2]);
                    obj.setNameEsLat(dts[3]);
                controller.save(obj);
            }
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataCountry.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
