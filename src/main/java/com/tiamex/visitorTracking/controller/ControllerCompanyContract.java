package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.CompanyContract;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompanyContract;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCompanyContract extends Controller<CompanyContract,RepositoryCompanyContract>{
    
    @Override
    protected boolean validate(CompanyContract obj)throws Exception{
        try{
            if(obj.getContractType()<=0){throw new Exception("companyContract.notValidContractType");}
            if(obj.getDistributorName().isEmpty()){throw new Exception("companyContract.noEmptyDistributorName");}
            if(obj.getDistributorEmail().isEmpty()){throw new Exception("companyContract.noEmptyDistributorEmail");}
            if(obj.getDistributorPhone().isEmpty()){throw new Exception("companyContract.noEmptyDistributorPhone");}
            if(obj.getSellerFirstName().isEmpty()){throw new Exception("companyContract.noEmptySellerFirstName");}
            if(obj.getSellerLastName().isEmpty()){throw new Exception("companyContract.noEmptySellerLastName");}
            if(obj.getSellerEmail().isEmpty()){throw new Exception("companyContract.noEmptySellerEmail");}
            if(obj.getSellerPhone().isEmpty()){throw new Exception("companyContract.noEmptySellerPhone");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(ControllerCompanyContract.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public CompanyContract save(CompanyContract newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CompanyContract original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setActive(newer.isActive());
                original.setContractEndDate(newer.getContractEndDate());
                original.setContractGracePeriod(newer.getContractGracePeriod());
                original.setContractStartDate(newer.getContractStartDate());
                original.setContractType(newer.getContractType());
                original.setDistributorAddress(newer.getDistributorAddress());
                original.setDistributorCity(newer.getDistributorCity());
                original.setDistributorCountry(newer.getDistributorCountry());
                original.setDistributorEmail(newer.getDistributorEmail());
                original.setDistributorName(newer.getDistributorName());
                original.setDistributorPhone(newer.getDistributorPhone());
                original.setDistributorState(newer.getDistributorState());
                original.setSellerFirstName(newer.getSellerFirstName());
                original.setSellerLastName(newer.getSellerLastName());
                original.setSellerEmail(newer.getSellerEmail());
                original.setSellerPhone(newer.getSellerPhone());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(ControllerCompanyContract.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
