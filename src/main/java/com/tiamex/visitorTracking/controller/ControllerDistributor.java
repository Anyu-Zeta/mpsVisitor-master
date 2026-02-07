package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Distributor;
import com.tiamex.visitorTracking.persistence.repository.RepositoryDistributor;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerDistributor extends Controller<Distributor,RepositoryDistributor>{
    
    @Override
    protected boolean validate(Distributor obj)throws Exception{
        try{
            if(obj.getDistributorName().isEmpty()){throw new Exception("distributor.notEmptyDistributorName");}
            if(obj.getDistributorEmail().isEmpty()){throw new Exception("distributor.notEmptyDistributorEmail");}
            if(obj.getSellerFirstName().isEmpty()){throw new Exception("distributor.notEmptySellerFirstName");}
            if(obj.getSellerLastName().isEmpty()){throw new Exception("distributor.notEmptySellerLastName");}
            if(obj.getSellerEmail().isEmpty()){throw new Exception("distributor.notEmptySellerEmail");}
            if(obj.getSellerPhone().isEmpty()){throw new Exception("distributor.notEmptySellerPhone");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerDistributor.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Distributor save(Distributor newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Distributor original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setActive(newer.isActive());
                original.setDistributorAddress(newer.getDistributorAddress());
                original.setDistributorCity(newer.getDistributorCity());
                original.setDistributorCountry(newer.getDistributorCountry());
                original.setDistributorEmail(newer.getDistributorEmail());
                original.setDistributorName(newer.getDistributorName());
                original.setDistributorPhone(newer.getDistributorPhone());
                original.setDistributorState(newer.getDistributorState());
                original.setSellerEmail(newer.getSellerEmail());
                original.setSellerFirstName(newer.getSellerFirstName());
                original.setSellerLastName(newer.getSellerLastName());
                original.setSellerPhone(newer.getSellerPhone());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerDistributor.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
