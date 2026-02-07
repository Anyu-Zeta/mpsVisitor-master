package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.AccessLogAttachment;
import com.tiamex.visitorTracking.persistence.repository.RepositoryAccessLogAttachment;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerAccessLogAttachment extends Controller<AccessLogAttachment,RepositoryAccessLogAttachment>{
    
    @Override
    protected boolean validate(AccessLogAttachment obj)throws Exception{
        try{
            if(obj.getAccessLog()<=0){throw new Exception("accessLogAttachment.notValidAccessLog");}
            //if(obj.getFileExtension().isEmpty()){throw new Exception("accessLogAttachment.notEmptyFileExtension");}
            //if(obj.getFileName().isEmpty()){throw new Exception("accessLogAttachment.notEmptyFileName");}
            //if(obj.getMimeType().isEmpty()){throw new Exception("accessLogAttachment.notEmptyMimeType");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public AccessLogAttachment save(AccessLogAttachment newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                AccessLogAttachment original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setDate(newer.getDate());
                original.setDescription(newer.getDescription());
                //original.setFileExtension(newer.getFileExtension());
                //original.setFileName(newer.getFileName());
                //original.setMimeType(newer.getMimeType());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
