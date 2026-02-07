package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerAppointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDB implements ApplicationRunner{
    
    /*@Autowired private CreateDataContractType createDataContractType;
    @Autowired private CreateDataLanguage createDataLanguage;
    @Autowired private CreateDataUserGroup createDataUserGroup;
    @Autowired private CreateDataConfiguration createDataConfiguration;
    @Autowired private CreateDataCompany createDataCompany;
    @Autowired private CreateDataCountry createDataCountry;
    @Autowired private CreateDataState createDataState;
    @Autowired private CreateDataAccessLog createDataAccessLog;*/
    
    //@Autowired private ControllerUser controllerUser;
    @Autowired private ControllerAppointment controllerAppointment;
    
    @Override
    public void run(ApplicationArguments args) throws Exception{
        
        //TiamexSMS.getInstance().sendMessage("7773277058","Hola");
        //TiamexSMS.getInstance().sendMessage("7351281008","Hola");
        /*createDataConfiguration.createDataTable();
        createDataCountry.createDataTable();
        createDataState.createDataTable();
        createDataContractType.createDataTable();
        createDataLanguage.createDataTable();
        createDataUserGroup.createDataTable();
        createDataCompany.createDataTable();
        
        /*createDataAccessLog.createDataTable();/**/
    }
}
