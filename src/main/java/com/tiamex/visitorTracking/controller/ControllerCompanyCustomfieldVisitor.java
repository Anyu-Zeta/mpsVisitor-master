package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.CompanyCustomfieldVisitor;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompanyCustomfieldVisitor;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCompanyCustomfieldVisitor extends Controller<CompanyCustomfieldVisitor,RepositoryCompanyCustomfieldVisitor>{
    
    @Override
    protected boolean validate(CompanyCustomfieldVisitor obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("companyCustomfieldVisitor.notValidCompany");}
            if(obj.isActiveCustomfield01()){if(obj.getNameCustomfield01().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield01");}}
            if(obj.isActiveCustomfield02()){if(obj.getNameCustomfield02().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield02");}}
            if(obj.isActiveCustomfield03()){if(obj.getNameCustomfield03().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield03");}}
            if(obj.isActiveCustomfield04()){if(obj.getNameCustomfield04().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield04");}}
            if(obj.isActiveCustomfield05()){if(obj.getNameCustomfield05().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield05");}}
            if(obj.isActiveCustomfield06()){if(obj.getNameCustomfield06().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield06");}}
            if(obj.isActiveCustomfield07()){if(obj.getNameCustomfield07().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield07");}}
            if(obj.isActiveCustomfield08()){if(obj.getNameCustomfield08().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield08");}}
            if(obj.isActiveCustomfield09()){if(obj.getNameCustomfield09().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield09");}}
            if(obj.isActiveCustomfield10()){if(obj.getNameCustomfield10().isEmpty()){throw new Exception("companyCustomfieldVisitor.notValidCustomfield10");}}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public CompanyCustomfieldVisitor save(CompanyCustomfieldVisitor newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                CompanyCustomfieldVisitor original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                
                original.setActiveCustomfield01(newer.isActiveCustomfield01());
                original.setActiveCustomfield02(newer.isActiveCustomfield02());
                original.setActiveCustomfield03(newer.isActiveCustomfield03());
                original.setActiveCustomfield04(newer.isActiveCustomfield04());
                original.setActiveCustomfield05(newer.isActiveCustomfield05());
                original.setActiveCustomfield06(newer.isActiveCustomfield06());
                original.setActiveCustomfield07(newer.isActiveCustomfield07());
                original.setActiveCustomfield08(newer.isActiveCustomfield08());
                original.setActiveCustomfield09(newer.isActiveCustomfield09());
                original.setActiveCustomfield10(newer.isActiveCustomfield10());
                original.setRequieredCustomfield01(newer.isRequieredCustomfield01());
                original.setRequieredCustomfield02(newer.isRequieredCustomfield02());
                original.setRequieredCustomfield03(newer.isRequieredCustomfield03());
                original.setRequieredCustomfield04(newer.isRequieredCustomfield04());
                original.setRequieredCustomfield05(newer.isRequieredCustomfield05());
                original.setRequieredCustomfield06(newer.isRequieredCustomfield06());
                original.setRequieredCustomfield07(newer.isRequieredCustomfield07());
                original.setRequieredCustomfield08(newer.isRequieredCustomfield08());
                original.setRequieredCustomfield09(newer.isRequieredCustomfield09());
                original.setRequieredCustomfield10(newer.isRequieredCustomfield10());
                original.setNameCustomfield01(newer.getNameCustomfield01());
                original.setNameCustomfield02(newer.getNameCustomfield02());
                original.setNameCustomfield03(newer.getNameCustomfield03());
                original.setNameCustomfield04(newer.getNameCustomfield04());
                original.setNameCustomfield05(newer.getNameCustomfield05());
                original.setNameCustomfield06(newer.getNameCustomfield06());
                original.setNameCustomfield07(newer.getNameCustomfield07());
                original.setNameCustomfield08(newer.getNameCustomfield08());
                original.setNameCustomfield09(newer.getNameCustomfield09());
                original.setNameCustomfield10(newer.getNameCustomfield10());
                
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
