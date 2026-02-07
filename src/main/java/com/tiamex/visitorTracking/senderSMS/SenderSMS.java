package com.tiamex.visitorTracking.senderSMS;

import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.persistence.model.Appointment;
import com.tiamex.visitorTracking.persistence.model.CompanyMessageSMS;
import com.tiamex.visitorTracking.persistence.model.Host;
import com.tiamex.visitorTracking.utils.Utils;
import java.util.Properties;
import java.util.logging.Logger;

/** @author cerimice **/
public abstract class SenderSMS{
    
    public abstract boolean sendMessage(String phone,String message) throws Exception;
    
    public boolean sendAppointmentMessage(VisitorTrackingUI ui,Appointment objAppointment) throws Exception{
        try{
            CompanyMessageSMS objCompanyMessageSMS = ui.getControllerCompany().getRepository().getOne(objAppointment.getCompany()).getListCompanyMessageSMSs().get(0);
            String message = objCompanyMessageSMS.getAppointmentMessage();
                Appointment obj = ui.getControllerAppointment().getRepository().getOne(objAppointment.getId());
                message = replaceMessageTags(ui.getLanguageUser(),message,obj);
            if(objAppointment.getVisitorPhone().isEmpty()){return false;}
            return sendMessage(objAppointment.getVisitorPhone(),message);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            throw ex;
        }
    }
    
        
    public boolean sendCheckInMessage(CompanyMessageSMS objCompanyMessageSMS,AccessLog objAccessLog,Host host) throws Exception{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/" +host.getObjLanguage().getInitials() + ".properties").openStream());
                
            String message = objCompanyMessageSMS.getCheckInMessage();
                message = replaceMessageTags(language,message,objAccessLog);
            if(objAccessLog.getHostId() <= 0){return false;}
            if(host.getCellPhone().isEmpty()){return false;}
            return sendMessage(host.getCellPhone(),message);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            throw ex;
        }
    }
    
    protected String replaceMessageTags(Properties language,String message,AccessLog objAccessLog) throws Exception{
        try{
            if(message.contains(":visitorName")) message = message.replaceAll(":visitorName",objAccessLog.getVisitorName());
            if(message.contains(":hostName")) message = message.replaceAll(":hostName",objAccessLog.getHostName());
            if(message.contains(":hostLocation")) message = message.replaceAll(":hostLocation",objAccessLog.getHostLocation());
            if(message.contains(":subject")) message = message.replaceAll(":subject",objAccessLog.getSubject());
            if(message.contains(":badge")) message = message.replaceAll(":badge",objAccessLog.getObjBadge().getName());
            if(message.contains(":code")) message = message.replaceAll(":code",objAccessLog.getCode());
            if(message.contains(":customField01")) message = message.replaceAll(":customField01",objAccessLog.getCustomField01());
            if(message.contains(":customField02")) message = message.replaceAll(":customField02",objAccessLog.getCustomField02());
            if(message.contains(":customField03")) message = message.replaceAll(":customField03",objAccessLog.getCustomField03());
            if(message.contains(":customField04")) message = message.replaceAll(":customField04",objAccessLog.getCustomField04());
            if(message.contains(":customField05")) message = message.replaceAll(":customField05",objAccessLog.getCustomField05());
            if(message.contains(":customField06")) message = message.replaceAll(":customField06",objAccessLog.getCustomField06());
            if(message.contains(":customField07")) message = message.replaceAll(":customField07",objAccessLog.getCustomField07());
            if(message.contains(":customField08")) message = message.replaceAll(":customField08",objAccessLog.getCustomField08());
            if(message.contains(":customField09")) message = message.replaceAll(":customField09",objAccessLog.getCustomField09());
            if(message.contains(":customField10")) message = message.replaceAll(":customField10",objAccessLog.getCustomField10());
            return message;
        }catch (Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    protected String replaceMessageTags(Properties language,String message,Appointment objAppointment) throws Exception{
        try{
            if(message.contains(":visitorName")) message = message.replaceAll(":visitorName",objAppointment.getVisitorName());
            if(message.contains(":hostName")) message = message.replaceAll(":hostName",objAppointment.getObjHost().getName());
            if(message.contains(":hostLocation")) message = message.replaceAll(":hostLocation",objAppointment.getObjHost().getObjLocation().getName());
            if(message.contains(":subject")) message = message.replaceAll(":subject",objAppointment.getSubject());
            if(message.contains(":code")) message = message.replaceAll(":code",objAppointment.getCode());
            if(message.contains(":customField01")) message = message.replaceAll(":customField01",objAppointment.getCustomField01());
            if(message.contains(":customField02")) message = message.replaceAll(":customField02",objAppointment.getCustomField02());
            if(message.contains(":customField03")) message = message.replaceAll(":customField03",objAppointment.getCustomField03());
            if(message.contains(":customField04")) message = message.replaceAll(":customField04",objAppointment.getCustomField04());
            if(message.contains(":customField05")) message = message.replaceAll(":customField05",objAppointment.getCustomField05());
            if(message.contains(":customField06")) message = message.replaceAll(":customField06",objAppointment.getCustomField06());
            if(message.contains(":customField07")) message = message.replaceAll(":customField07",objAppointment.getCustomField07());
            if(message.contains(":customField08")) message = message.replaceAll(":customField08",objAppointment.getCustomField08());
            if(message.contains(":customField09")) message = message.replaceAll(":customField09",objAppointment.getCustomField09());
            if(message.contains(":customField10")) message = message.replaceAll(":customField10",objAppointment.getCustomField10());
            return message;
        }catch (Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
}
