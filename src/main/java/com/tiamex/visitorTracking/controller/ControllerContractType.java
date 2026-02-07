package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.ContractType;
import com.tiamex.visitorTracking.persistence.repository.RepositoryContractType;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerContractType extends Controller<ContractType,RepositoryContractType>{
    
    @Override
    protected boolean validate(ContractType obj)throws Exception{
        try{
            if(obj.getName().isEmpty()){throw new Exception("contractType.notEmptyName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public ContractType save(ContractType newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                ContractType original = getRepository().findById(newer.getId()).get();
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
}
