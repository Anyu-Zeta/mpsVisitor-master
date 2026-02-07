package com.tiamex.visitorTracking;

import com.tiamex.visitorTracking.controller.ControllerConfiguration;
import com.tiamex.visitorTracking.testing.createDB.CreateDB;
import java.io.File;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VisitorTrackingApplication{
    
    @Getter @Autowired private ControllerConfiguration controllerConfiguration;
    @Getter @Autowired private CreateDB createDB;
    
    private static String baseDir = "";
    public static String getBaseDir(){
        if (baseDir.isEmpty()){baseDir = "./media";}
        return baseDir;
    }
    
    private static void createDirs(){
        File file;
        file = new File(getBaseDir());
            if(!file.exists()){file.mkdir();}
        
        file = new File(getBaseDir()+"/background");
            if(!file.exists()){file.mkdir();}
        
        file = new File(getBaseDir()+"/blackList");
            if(!file.exists()){file.mkdir();}
        
        file = new File(getBaseDir()+"/company");
            if(!file.exists()){file.mkdir();}
            file = new File(getBaseDir()+"/company/logo");
                if(!file.exists()){file.mkdir();}
        
        file = new File(getBaseDir()+"/host");
            if(!file.exists()){file.mkdir();}
        
        file = new File(getBaseDir()+"/legal");
            if(!file.exists()){file.mkdir();}
            file = new File(getBaseDir()+"/legal/en_usa");
                if(!file.exists()){file.mkdir();}
            file = new File(getBaseDir()+"/legal/es_lat");
                if(!file.exists()){file.mkdir();}

        file = new File(getBaseDir()+"/media");
            if(!file.exists()){file.mkdir();}
            file = new File(getBaseDir()+"/media/accessLog");
                if(!file.exists()){file.mkdir();}
                file = new File(getBaseDir()+"/media/accessLog/attachment");
                    if(!file.exists()){file.mkdir();}
            file = new File(getBaseDir()+"/media/appointment");
                if(!file.exists()){file.mkdir();}
                file = new File(getBaseDir()+"/media/appointment/attachment");
                    if(!file.exists()){file.mkdir();}
        
        file = new File(getBaseDir()+"/templates");
            if(!file.exists()){file.mkdir();}
            file = new File(getBaseDir()+"/templates/mailer");
                if(!file.exists()){file.mkdir();}
                file = new File(getBaseDir()+"/templates/mailer/en_usa");
                    if(!file.exists()){file.mkdir();}
                file = new File(getBaseDir()+"/templates/mailer/es_lat");
                    if(!file.exists()){file.mkdir();}
        
        file = new File(getBaseDir()+"/user");
            if(!file.exists()){file.mkdir();}
    }
    
    public static void main(String[] args){
        SpringApplication.run(VisitorTrackingApplication.class,args);
        createDirs();
    }
}
