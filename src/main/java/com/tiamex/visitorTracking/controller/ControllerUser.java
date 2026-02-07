package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.mailer.MailerBase;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.persistence.repository.RepositoryUser;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerUser extends Controller<User,RepositoryUser>{
    @Override
    public boolean validate(User obj) throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("user.notValidCompany");}
            if(obj.getEmail().isEmpty()){throw new Exception("user.notEmptyEmail");}
            if(obj.getLanguage()<=0){throw new Exception("user.notValidLanguage");}
            if(obj.getName().isEmpty()){throw new Exception("user.notEmptyName");}
            if(obj.getNickname().isEmpty()){throw new Exception("user.notEmptyNickname");}
            if(obj.getUserGroup()<=0){throw new Exception("user.notValidUserGroup");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public User save(User newer) throws Exception{
        try{
            if(validate(newer)){
                if(newer.getId() == 0){
                    newer.setAcceptEULA(false);
                    newer.setActive(true);
                    newer.setChangePassword(true);
                    newer.setPassword(Utils.encryptMD5(newer.getNickname()));
                    if(!getRepository().getByEmailOrderByEmail(newer.getEmail()).isEmpty()){throw new Exception("user.notValidEmailRepeat");}
                    User obj = getRepository().save(newer);
                    obj = getRepository().getOne(obj.getId());
                    MailerBase mailer = new MailerBase(obj.getObjCompany().getListCompanyMailings().get(0),Element.getUI());
                        mailer.sendMessageUserNew(getRepository().getOne(obj.getId()));
                    return obj;
                }
                User original =getRepository().findById(newer.getId()).get();
                if(original==null){return getRepository().save(newer);}
                original.setCellPhone(newer.getCellPhone());
                original.setEmail(newer.getEmail());
                original.setLanguage(newer.getLanguage());
                original.setName(newer.getName());
                original.setNickname(newer.getNickname());
                original.setUserGroup(newer.getUserGroup());
                original.setActive(newer.isActive());
                original.setAcceptEULA(newer.isAcceptEULA());
                original.setChangePassword(newer.isChangePassword());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public User login(String user, String password) throws Exception{
        try{
            if(user.isEmpty()){throw new Exception("userController.notEmptyUser");}
            if(password.isEmpty()){throw new Exception("userController.notEmptyPassword");}
            List<User> list = getRepository().getByEmailOrderByEmail(user);
            if(list.isEmpty()){throw new Exception("userController.notFoundUser");}
            User objUser = list.get(0);
            if(!objUser.getPassword().equals(Utils.encryptMD5(password))){throw new Exception("userController.notValidPassword");}
            return objUser;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean inactivate(String email){
        try{
            List<User> list = getRepository().getByEmailOrderByEmail(email);
            if(list.isEmpty()){return false;}
            User objUser = list.get(0);
                objUser.setActive(false);
            getRepository().save(objUser);
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean setActive(User user,boolean active){
        try{
            User objUser = getRepository().getOne(user.getId());
                objUser.setActive(active);
            getRepository().save(objUser);
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean restorePassword(User user) throws Exception{
        try{
            User objUser = getRepository().findById(user.getId()).get();
                objUser.setChangePassword(true);
                objUser.setPassword(Utils.encryptMD5(objUser.getNickname()));
            objUser = getRepository().save(user);
            MailerBase mailer = new MailerBase(user.getObjCompany().getListCompanyMailings().get(0),Element.getUI());
            return mailer.sendMessageUserRestorePassword(objUser);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean changePassword(User usuario,String pass,String new1,String new2) throws Exception{
        try{
            User objUser = getRepository().getOne(usuario.getId());

            if(pass.isEmpty()){throw new Exception("userController.errorChangePasswordPasswordIsEmpty");}
            if(new1.isEmpty()){throw new Exception("userController.errorChangePasswordNewPasswordIsEmpty");}
            if(new2.isEmpty()){throw new Exception("userController.errorChangePasswordNewPasswordConfirmIsEmpty");}
            if(!Utils.encryptMD5(pass).equals(objUser.getPassword())){throw new Exception("userController.errorChangePasswordOldPasswordNotValid");}
            if(!new1.equals(new2)){throw new Exception("userController.errorChangePasswordNewPasswordConfirm");}
            if(pass.equals(new1)){throw new Exception("userController.errorChangePasswordNewPasswordSameOldPassword");}
            if(Utils.validateFormatPassword(new1)){throw new Exception("userController.errorChangePasswordNotValidFormat");}
            
            objUser.setPassword(Utils.encryptMD5(new1));
            objUser.setChangePassword(false);
            objUser = getRepository().save(objUser);
            return objUser != null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            throw ex;
        }
    }
}
