package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerAccessLog;
import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.utils.Utils;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataAccessLog{
    @Autowired ControllerAccessLog controllerAccessLog;
    
    public boolean createDataTable() throws Exception{
        try{
            AccessLog objAccessLog = new AccessLog();
                objAccessLog.setCheckIn(Utils.getDateUniversal());
                objAccessLog.setCheckOut(null);
                objAccessLog.setCompany(1);
                objAccessLog.setCustomField01("");
                objAccessLog.setCustomField02("");
                objAccessLog.setCustomField03("");
                objAccessLog.setCustomField04("");
                objAccessLog.setCustomField05("");
                objAccessLog.setCustomField06("");
                objAccessLog.setCustomField07("");
                objAccessLog.setCustomField08("");
                objAccessLog.setCustomField09("");
                objAccessLog.setCustomField10("");
                objAccessLog.setDevice(1);
                objAccessLog.setBadge(1);
                objAccessLog.setHostId(0);
                objAccessLog.setHostLocation("Lcation 1");
                objAccessLog.setHostName("Cesar Minauro");
                objAccessLog.setSubject("Revisión de agenda de trabajo");
                objAccessLog.setVisitorId(0);
                objAccessLog.setVisitorName("Juan Bahena");
            objAccessLog = controllerAccessLog.getRepository().save(objAccessLog);
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataAccessLog.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
