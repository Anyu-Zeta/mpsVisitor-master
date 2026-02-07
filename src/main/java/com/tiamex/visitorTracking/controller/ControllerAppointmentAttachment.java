package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.AppointmentAttachment;
import com.tiamex.visitorTracking.persistence.repository.RepositoryAppointmentAttachment;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerAppointmentAttachment extends Controller<AppointmentAttachment,RepositoryAppointmentAttachment>{
    
    @Override
    protected boolean validate(AppointmentAttachment obj)throws Exception{
        try{
            if(obj.getAppointment()<=0){throw new Exception("appointmentAttachment.notValidAppointment");}
            if(obj.getFileExtension().isEmpty()){throw new Exception("appointmentAttachment.notEmptyFileExtension");}
            if(obj.getFileName().isEmpty()){throw new Exception("appointmentAttachment.notEmptyFileName");}
            if(obj.getMimeType().isEmpty()){throw new Exception("appointmentAttachment.notEmptyFileMimeType");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public AppointmentAttachment save(AppointmentAttachment newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                AppointmentAttachment original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setAppointment(newer.getAppointment());
                original.setDescription(newer.getDescription());
                original.setFileExtension(newer.getFileExtension());
                original.setFileName(newer.getFileName());
                original.setMimeType(newer.getMimeType());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
