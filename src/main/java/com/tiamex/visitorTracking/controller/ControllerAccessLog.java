package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.mailer.MailerBase;
import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.persistence.model.CompanyMessageSMS;
import com.tiamex.visitorTracking.persistence.model.Host;
import com.tiamex.visitorTracking.persistence.repository.RepositoryAccessLog;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import com.tiamex.visitorTracking.persistence.repository.RepositoryHost;
import com.tiamex.visitorTracking.senderSMS.TiamexSMS;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerAccessLog extends Controller<AccessLog,RepositoryAccessLog>{
    
    @Autowired private RepositoryCompany repositoryCompany;
    @Autowired private RepositoryHost repositoryHost;
    
    @Override
    protected boolean validate(AccessLog obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("accessLog.notValidCompany");}
            if(obj.getDevice()<=0){throw new Exception("accessLog.notValidDevice");}
            if(obj.getHostLocation().isEmpty()){throw new Exception("accessLog.notEmptyHostLocation");}
            if(obj.getHostName().isEmpty()){throw new Exception("accessLog.notEmptyHostName");}
            if(obj.getSubject().isEmpty()){throw new Exception("accessLog.notEmptySubject");}
            if(obj.getVisitorName().isEmpty()){throw new Exception("accessLog.notEmptyVisitorName");}
            
            CompanyCustomfield ccf = repositoryCompany.findById(obj.getCompany()).get().getListCompanyCustomfieldAccessLogs().get(0);
            if(ccf.isActiveCustomfield01()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField01().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield01");}}}
            if(ccf.isActiveCustomfield02()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField02().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield02");}}}
            if(ccf.isActiveCustomfield03()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField03().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield04");}}}
            if(ccf.isActiveCustomfield04()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField04().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield04");}}}
            if(ccf.isActiveCustomfield05()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField05().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield05");}}}
            if(ccf.isActiveCustomfield06()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField06().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield06");}}}
            if(ccf.isActiveCustomfield07()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField07().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield07");}}}
            if(ccf.isActiveCustomfield08()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField08().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield08");}}}
            if(ccf.isActiveCustomfield09()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField09().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield09");}}}
            if(ccf.isActiveCustomfield10()){if(ccf.isRequieredCustomfield01()){if(obj.getCustomField10().isEmpty()){throw new Exception("accessLog.notEmptyCustomfield10");}}}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public AccessLog save(AccessLog newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){
                    return getRepository().save(newer);
                }
                
                AccessLog original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setCheckIn(newer.getCheckIn());
                original.setCheckOut(newer.getCheckOut());
                original.setCustomField01(newer.getCustomField01());
                original.setCustomField01(newer.getCustomField02());
                original.setCustomField01(newer.getCustomField03());
                original.setCustomField01(newer.getCustomField04());
                original.setCustomField01(newer.getCustomField05());
                original.setCustomField01(newer.getCustomField06());
                original.setCustomField01(newer.getCustomField07());
                original.setCustomField01(newer.getCustomField08());
                original.setCustomField01(newer.getCustomField09());
                original.setCustomField01(newer.getCustomField10());
                original.setHostId(newer.getHostId());
                original.setHostLocation(newer.getHostLocation());
                original.setHostName(newer.getHostName());
                original.setSubject(newer.getSubject());
                original.setVisitorId(newer.getVisitorId());
                original.setVisitorName(newer.getVisitorName());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean createCheckOut(AccessLog accessLog) throws Exception{
        try{
            AccessLog objAccessLog = Element.getUI().getControllerAccessLog().getRepository().getOne(accessLog.getId());
                objAccessLog.setCheckOut(Utils.getDateUniversal());
                save(objAccessLog);
            Badge objBadge = Element.getUI().getControllerBadge().getRepository().getOne(accessLog.getBadge());
                objBadge.setAvailable(true);
                Element.getUI().getControllerBadge().getRepository().save(objBadge);
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean sendCheckInEmail(AccessLog accessLog,String timeZone) throws Exception{
        try{
            Host host = repositoryHost.getOne(accessLog.getHostId());
            CompanyMailing cm = repositoryCompany.getOne(accessLog.getCompany()).getListCompanyMailings().get(0);
            MailerBase mailerBase = new MailerBase(cm,Element.getUI());
            return mailerBase.sendCheckInMessage(accessLog,host,timeZone);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean sendCheckInSMS(AccessLog accessLog,String timeZone) throws Exception{
        try{
            Host host = repositoryHost.getOne(accessLog.getHostId());
            CompanyMessageSMS sms = repositoryCompany.getOne(accessLog.getCompany()).getListCompanyMessageSMSs().get(0);
            return TiamexSMS.getInstance().sendCheckInMessage(sms,accessLog,host);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
