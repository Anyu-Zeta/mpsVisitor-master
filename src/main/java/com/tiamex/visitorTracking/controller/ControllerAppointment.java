package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.mailer.MailerBase;
import com.tiamex.visitorTracking.persistence.model.Appointment;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.persistence.repository.RepositoryAppointment;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import com.tiamex.visitorTracking.senderSMS.TiamexSMS;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerAppointment extends Controller<Appointment,RepositoryAppointment>{
    
    @Autowired private RepositoryCompany repositoryCompany;
    
    @Override
    protected boolean validate(Appointment obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("appointment.notValidCompany");}
            if(obj.getHost()<=0){throw new Exception("appointment.notValidHost");}
            if(obj.getSubject().isEmpty()){throw new Exception("appointment.notEmptySubject");}
            if(obj.getVisitorName().isEmpty()){throw new Exception("appointment.notEmptyVisitorName");}
            if(obj.getVisitorEmail().isEmpty()){throw new Exception("appointment.notEmptyVisitorEmail");}
            
            CompanyCustomfield ccf = repositoryCompany.findById(obj.getCompany()).get().getListCompanyCustomfieldAccessLogs().get(0);
            if(ccf.isActiveCustomfield01()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField01().isEmpty()){throw new Exception("appointment.notEmptyCustomfield01");}}}
            if(ccf.isActiveCustomfield02()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField02().isEmpty()){throw new Exception("appointment.notEmptyCustomfield02");}}}
            if(ccf.isActiveCustomfield03()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField03().isEmpty()){throw new Exception("appointment.notEmptyCustomfield04");}}}
            if(ccf.isActiveCustomfield04()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField04().isEmpty()){throw new Exception("appointment.notEmptyCustomfield04");}}}
            if(ccf.isActiveCustomfield05()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField05().isEmpty()){throw new Exception("appointment.notEmptyCustomfield05");}}}
            if(ccf.isActiveCustomfield06()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField06().isEmpty()){throw new Exception("appointment.notEmptyCustomfield06");}}}
            if(ccf.isActiveCustomfield07()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField07().isEmpty()){throw new Exception("appointment.notEmptyCustomfield07");}}}
            if(ccf.isActiveCustomfield08()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField08().isEmpty()){throw new Exception("appointment.notEmptyCustomfield08");}}}
            if(ccf.isActiveCustomfield09()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField09().isEmpty()){throw new Exception("appointment.notEmptyCustomfield09");}}}
            if(ccf.isActiveCustomfield10()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField10().isEmpty()){throw new Exception("appointment.notEmptyCustomfield10");}}}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerAppointment.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Appointment save(Appointment newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){
                    return getRepository().save(newer);
                }
                
                Appointment original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setAppointmentDate(newer.getAppointmentDate());
                original.setActive(newer.isActive());
                original.setHost(newer.getHost());
                original.setNote(newer.getNote());
                original.setSubject(newer.getSubject());
                original.setVisitorId(newer.getVisitorId());
                original.setVisitorName(newer.getVisitorName());
                original.setVisitorPhone(newer.getVisitorPhone());
                original.setVisitorEmail(newer.getVisitorEmail());
                original.setCustomField01(newer.getCustomField01());
                original.setCustomField02(newer.getCustomField02());
                original.setCustomField03(newer.getCustomField03());
                original.setCustomField04(newer.getCustomField04());
                original.setCustomField05(newer.getCustomField05());
                original.setCustomField06(newer.getCustomField06());
                original.setCustomField07(newer.getCustomField07());
                original.setCustomField08(newer.getCustomField08());
                original.setCustomField09(newer.getCustomField09());
                original.setCustomField10(newer.getCustomField10());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerAppointment.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean sendAppointmentEmail(VisitorTrackingUI ui,Appointment obj) throws Exception{
        try{
            CompanyMailing companyMailing = ui.getControllerCompany().getRepository().getOne(ui.getCompany().getId()).getListCompanyMailings().get(0);
            MailerBase mailerBase = new MailerBase(companyMailing,ui);
            return mailerBase.sendAppointmentMessage(obj,ui.getLanguageUser(),ui.getTimeZone());
        }catch(Exception ex){
            Logger.getLogger(ControllerAppointment.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean sendAppointmentMessageSMS(VisitorTrackingUI ui,Appointment obj) throws Exception{
        try{
            TiamexSMS sender = TiamexSMS.getInstance();
            return sender.sendAppointmentMessage(ui,obj);
        }catch(Exception ex){
            Logger.getLogger(ControllerAppointment.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
