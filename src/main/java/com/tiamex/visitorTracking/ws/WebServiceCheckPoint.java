package com.tiamex.visitorTracking.ws;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCheckPointRecord;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCheckPoint;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.ws.container.CheckPointRecordM;
import com.tiamex.visitorTracking.persistence.model.CheckPointRecord;
import com.tiamex.visitorTracking.persistence.model.CheckPoint;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class WebServiceCheckPoint {
    
    @Autowired
    RepositoryCheckPointRecord repositoryCheckPointRecord;
    
    @Autowired
    RepositoryCheckPoint repositoryCheckPoint;
    
    @RequestMapping(value = "CheckPointRecord/saveCheckPointRecord", //
            method = RequestMethod.POST, //
            produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseBody
    public Object saveCheckPointRecord(@RequestBody String data){
        long id = -1;
        
        CheckPointRecordM objFromMobile = null;
        Gson gson = new GsonBuilder().setLenient().create();
        
        try{
            
            objFromMobile = gson.fromJson(data, CheckPointRecordM.class);
            
            //System.out.println("(Service Side) Checkpoint data receive: " + data);
            
            
            //System.out.println("(Service Side) Object from mobile CheckPoint ID: " + objFromMobile.getCheckPoint());
            
            /*Optional<CheckPoint> objCheckPoint = repositoryCheckPoint.findById(objFromMobile.getCheckPoint());
            if (objCheckPoint.isEmpty()) {
                return new ResponseStatusException(HttpStatus.NO_CONTENT, "Check Point no encontrado");
            }/**/
            CheckPoint objCheckPoint = repositoryCheckPoint.getOne(objFromMobile.getCheckPoint());
            if (objCheckPoint == null) {
                return new ResponseStatusException(HttpStatus.NO_CONTENT, "Check Point no encontrado");
            }
            
            LocalDateTime checkPointRecordDate = Utils.getDateUniversal();
            
            CheckPointRecord objNew = new CheckPointRecord();
            
            objNew.setCheckDate(checkPointRecordDate);
            objNew.setCheckPoint(objFromMobile.getCheckPoint());
            objNew.setCompany(objFromMobile.getCompany());
            objNew.setDevice(objFromMobile.getDevice());
            objNew.setLat(objFromMobile.getLat());
            objNew.setLon(objFromMobile.getLon());
            
            //System.out.println("Hasta aca funcionaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
            
            id = repositoryCheckPointRecord.save(objNew).getId();
            
        }catch (JsonSyntaxException ex) {
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.toString());
            return -1;
        }
    
        return id;
    }
}
