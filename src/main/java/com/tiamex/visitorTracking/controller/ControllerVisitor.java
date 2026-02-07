package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfieldVisitor;
import com.tiamex.visitorTracking.persistence.model.Visitor;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import com.tiamex.visitorTracking.persistence.repository.RepositoryVisitor;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerVisitor extends Controller<Visitor,RepositoryVisitor>{
    @Autowired private RepositoryCompany repositoryCompany;
    
    @Override
    protected boolean validate(Visitor obj)throws Exception{
        try{
            if(obj.getCompany()<=0){throw new Exception("visitor.notValidCompany");}
            if(obj.getName().isEmpty()){throw new Exception("visitor.notEmptyName");}
            
            CompanyCustomfieldVisitor ccv = repositoryCompany.findById(obj.getCompany()).get().getListCompanyCustomFieldVisitors().get(0);
            if(ccv.isActiveCustomfield01()){if(ccv.isRequieredCustomfield01()){if(obj.getCustomField01().isEmpty()){throw new Exception("visitor.notEmptyCustomfield01");}}}
            if(ccv.isActiveCustomfield02()){if(ccv.isRequieredCustomfield02()){if(obj.getCustomField02().isEmpty()){throw new Exception("visitor.notEmptyCustomfield02");}}}
            if(ccv.isActiveCustomfield03()){if(ccv.isRequieredCustomfield03()){if(obj.getCustomField03().isEmpty()){throw new Exception("visitor.notEmptyCustomfield03");}}}
            if(ccv.isActiveCustomfield04()){if(ccv.isRequieredCustomfield04()){if(obj.getCustomField04().isEmpty()){throw new Exception("visitor.notEmptyCustomfield04");}}}
            if(ccv.isActiveCustomfield05()){if(ccv.isRequieredCustomfield05()){if(obj.getCustomField05().isEmpty()){throw new Exception("visitor.notEmptyCustomfield05");}}}
            if(ccv.isActiveCustomfield06()){if(ccv.isRequieredCustomfield06()){if(obj.getCustomField06().isEmpty()){throw new Exception("visitor.notEmptyCustomfield06");}}}
            if(ccv.isActiveCustomfield07()){if(ccv.isRequieredCustomfield07()){if(obj.getCustomField07().isEmpty()){throw new Exception("visitor.notEmptyCustomfield07");}}}
            if(ccv.isActiveCustomfield08()){if(ccv.isRequieredCustomfield08()){if(obj.getCustomField08().isEmpty()){throw new Exception("visitor.notEmptyCustomfield08");}}}
            if(ccv.isActiveCustomfield09()){if(ccv.isRequieredCustomfield09()){if(obj.getCustomField09().isEmpty()){throw new Exception("visitor.notEmptyCustomfield09");}}}
            if(ccv.isActiveCustomfield10()){if(ccv.isRequieredCustomfield10()){if(obj.getCustomField10().isEmpty()){throw new Exception("visitor.notEmptyCustomfield10");}}}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Visitor save(Visitor newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){return getRepository().save(newer);}
                Visitor original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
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
                original.setEmail(newer.getEmail());
                original.setCellPhone(newer.getCellPhone());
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
