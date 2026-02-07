package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.State;
import com.tiamex.visitorTracking.persistence.repository.RepositoryState;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerState extends Controller<State,RepositoryState>{
    
    @Override
    protected boolean validate(State obj)throws Exception{
        try{
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerState.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public State save(State newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                State original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setCountry(newer.getCountry());
                original.setName(newer.getName());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerState.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
