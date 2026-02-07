package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.mailer.MailerBase;
import com.tiamex.visitorTracking.persistence.model.Host;
import com.tiamex.visitorTracking.persistence.repository.RepositoryHost;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerHost extends Controller<Host,RepositoryHost>{
    
    @Override
    protected boolean validate(Host obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("host.notValidCompany");}
            if(obj.getEmail().isEmpty()){throw new Exception("host.notEmptyEmail");}
            if(obj.getLanguage()<=0){throw new Exception("host.notValidLanguage");}
            if(obj.getLocation()<=0){throw new Exception("host.notValidLocation");}
            if(obj.getName().isEmpty()){throw new Exception("host.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Host save(Host newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){
                    if(!getRepository().getByEmail(newer.getEmail()).isEmpty()){throw new Exception("host.notValidEmailRepeat");}
                    String password = Utils.createRandomString();
                    newer.setPassword(Utils.encryptMD5(password));
                    newer.setChangePassword(true);
                    newer.setAcceptEULA(false);
                    newer.setActive(true);
                    Host objHost = getRepository().save(newer);
                        objHost = getRepository().getOne(objHost.getId());
                    MailerBase mailerBase = new MailerBase(objHost.getObjCompany().getListCompanyMailings().get(0),Element.getUI());
                    if(mailerBase.sendMessageHostNew(objHost,password)){
                        return objHost;
                    }
                }
                Host original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setActive(newer.isActive());
                original.setAcceptEULA(newer.isAcceptEULA());
                original.setLanguage(newer.getLanguage());
                original.setLocation(newer.getLocation());
                original.setCellPhone(newer.getCellPhone());
                original.setName(newer.getName());
                original.setEmail(newer.getEmail());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean restorePassword(Host host) throws Exception{
        try{
            String password = Utils.createRandomString();
            Host objHost = getRepository().findById(host.getId()).get();
                objHost.setChangePassword(true);
                objHost.setPassword(Utils.encryptMD5(password));
            objHost = getRepository().save(objHost);
            MailerBase mailer = new MailerBase(objHost.getObjCompany().getListCompanyMailings().get(0),Element.getUI());
            return mailer.sendMessageHostRestorePassword(objHost,password);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean inactivate(long company,String email){
        try{
            List<Host> list = getRepository().getByEmail(email);
            if(list.isEmpty()){return false;}
            Host objHost = list.get(0);
                objHost.setActive(false);
            getRepository().save(objHost);
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean setActive(Host host,boolean active){
        try{
            Host objHost = getRepository().getOne(host.getId());
                objHost.setActive(active);
            getRepository().save(objHost);
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public Host login(long company,String host, String password) throws Exception{
        try{
            if(host.isEmpty()){throw new Exception("hostController.notEmptyHost");}
            if(password.isEmpty()){throw new Exception("hostController.notEmptyPassword");}
            List<Host> list = this.getRepository().getByEmail(host);
            if(list.isEmpty()){throw new Exception("hostController.notFoundHost");}
            Host objHost = list.get(0);
            if(!objHost.getPassword().equals(Utils.encryptMD5(password))){throw new Exception("hostController.notValidPassword");}
            return objHost;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean changePassword(Host usuario,String pass,String new1,String new2) throws Exception{
        try{
            Host objHost = getRepository().getOne(usuario.getId());

            if(pass.isEmpty()){throw new Exception("hostController.errorChangePasswordPasswordIsEmpty");}
            if(new1.isEmpty()){throw new Exception("hostController.errorChangePasswordNewPasswordIsEmpty");}
            if(new2.isEmpty()){throw new Exception("hostController.errorChangePasswordNewPasswordConfirmIsEmpty");}
            if(!Utils.encryptMD5(pass).equals(objHost.getPassword())){throw new Exception("hostController.errorChangePasswordOldPasswordNotValid");}
            if(!new1.equals(new2)){throw new Exception("hostController.errorChangePasswordNewPasswordConfirm");}
            if(pass.equals(new1)){throw new Exception("hostController.errorChangePasswordNewPasswordSameOldPassword");}
            if(Utils.validateFormatPassword(new1)){throw new Exception("hostController.errorChangePasswordNotValidFormat");}
            
            objHost.setPassword(Utils.encryptMD5(new1));
            objHost.setChangePassword(false);
            objHost = getRepository().save(objHost);
            return objHost != null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            throw ex;
        }
    }
}
