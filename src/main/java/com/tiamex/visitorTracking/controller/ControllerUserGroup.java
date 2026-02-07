package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.persistence.model.UserGroup;
import com.tiamex.visitorTracking.persistence.repository.RepositoryUserGroup;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerUserGroup extends Controller<UserGroup,RepositoryUserGroup>{
    
    @Override
    protected boolean validate(UserGroup obj)throws Exception{
        try{
            if(obj.getName().isEmpty()){throw new Exception("userGroup.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public UserGroup save(UserGroup newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                UserGroup original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setName(newer.getName());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public List<UserGroup> getByUser(User user){
        try{
            return getRepository().getByUser(user.getObjUserGroup().isRootUser()?1:2);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
