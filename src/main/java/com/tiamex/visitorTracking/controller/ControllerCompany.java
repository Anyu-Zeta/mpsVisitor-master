package com.tiamex.visitorTracking.controller;

import com.tiamex.visitorTracking.mailer.MailerBase;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfieldVisitor;
import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.persistence.model.CompanyMessageSMS;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.persistence.repository.RepositoryCompany;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class ControllerCompany extends Controller<Company,RepositoryCompany>{
    @Autowired private ControllerUser controllerUser;
    @Autowired private ControllerCompanyMailing controllerCompanyMailing;
    @Autowired private ControllerCompanyMessageSMS controllerCompanyMessageSMS;
    @Autowired private ControllerCompanyCustomfieldVisitor controllerCompanyCustomfieldVisitor;
    @Autowired private ControllerCompanyCustomfield controllerCompanyCustomfieldAccessLog;
    
    @Override
    protected boolean validate(Company obj)throws Exception{
        try{
            if(obj.getCompanyLanguage()<=0){throw new Exception("company.notValidCompanyLanguage");}
            if(obj.getCompanyName().isEmpty()){throw new Exception("company.notEmptyCompanyName");}
            if(obj.getContactEmail().isEmpty()){throw new Exception("company.notEmptyContactEmail");}
            if(obj.getContactMovilPhone().isEmpty()){throw new Exception("company.notEmptyContactMovilPhone");}
            if(obj.getContactFirstName().isEmpty()){throw new Exception("company.notEmptyContactFirstName");}
            if(obj.getContactLastName().isEmpty()){throw new Exception("company.notEmptyContactLastName");}
            return true;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Company save(Company newer) throws Exception{
        try {
            if(validate(newer)){
                if(newer.getId() == 0){
                    Company obj = getRepository().save(newer);
                        obj = getRepository().findById(obj.getId()).get();
                        System.out.println("createCompanyCustomfieldVisitor");
                        createCompanyCustomfieldVisitor(obj);
                        System.out.println("createCompanyCustomfieldAccessLog");
                        createCompanyCustomfieldAccessLog(obj);
                        System.out.println("createBasicCompanyMailing");
                        createBasicCompanyMailing(obj);
                        System.out.println("createBasicCompanyMessageSMS");
                        createBasicCompanyMessageSMS(obj);
                        System.out.println("createBasicCompanyMessageSMS");
                        createBasicUser(obj);
                    return obj;
                }
                Company original = getRepository().findById(newer.getId()).get();
                if(original == null){return getRepository().save(newer);}
                original.setActive(newer.isActive());
                original.setCompanyAddress(newer.getCompanyAddress());
                original.setCompanyCity(newer.getCompanyCity());
                original.setCompanyCountry(newer.getCompanyCountry());
                original.setCompanyCountryCode(newer.getCompanyCountryCode());
                original.setCompanyLanguage(newer.getCompanyLanguage());
                original.setCompanyName(newer.getCompanyName());
                original.setCompanyPhone(newer.getCompanyPhone());
                original.setCompanyState(newer.getCompanyState());
                original.setCompanyWebsite(newer.getCompanyWebsite());
                original.setCompanyZipCode(newer.getCompanyZipCode());
                original.setContactAdress(newer.getContactAdress());
                original.setContactCity(newer.getContactCity());
                original.setContactCountry(newer.getContactCountry());
                original.setContactEmail(newer.getContactEmail());
                original.setContactFirstName(newer.getContactFirstName());
                original.setContactLastName(newer.getContactLastName());
                original.setContactNote(newer.getContactNote());
                original.setContactPhone(newer.getContactPhone());
                original.setContactMovilPhone(newer.getContactMovilPhone());
                original.setContactState(newer.getContactState());
                original.setContactZipCode(newer.getContactZipCode());
                return getRepository().save(original);
            }
            return null;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    private CompanyCustomfieldVisitor createCompanyCustomfieldVisitor(Company company) throws Exception{
        try{
            CompanyCustomfieldVisitor objCompanyCustomfieldVisitor = new CompanyCustomfieldVisitor();
                objCompanyCustomfieldVisitor.setCompany(company.getId());
                objCompanyCustomfieldVisitor.setActiveCustomfield01(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield02(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield03(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield04(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield05(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield06(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield07(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield08(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield09(false);
                objCompanyCustomfieldVisitor.setActiveCustomfield10(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield01(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield02(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield03(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield04(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield05(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield06(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield07(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield08(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield09(false);
                objCompanyCustomfieldVisitor.setRequieredCustomfield10(false);
                objCompanyCustomfieldVisitor.setNameCustomfield01("");
                objCompanyCustomfieldVisitor.setNameCustomfield02("");
                objCompanyCustomfieldVisitor.setNameCustomfield03("");
                objCompanyCustomfieldVisitor.setNameCustomfield04("");
                objCompanyCustomfieldVisitor.setNameCustomfield05("");
                objCompanyCustomfieldVisitor.setNameCustomfield06("");
                objCompanyCustomfieldVisitor.setNameCustomfield07("");
                objCompanyCustomfieldVisitor.setNameCustomfield08("");
                objCompanyCustomfieldVisitor.setNameCustomfield09("");
                objCompanyCustomfieldVisitor.setNameCustomfield10("");
            return controllerCompanyCustomfieldVisitor.save(objCompanyCustomfieldVisitor);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    private CompanyCustomfield createCompanyCustomfieldAccessLog(Company company) throws Exception{
        try{
            CompanyCustomfield objCompanyCustomfieldAccessLog = new CompanyCustomfield();
                objCompanyCustomfieldAccessLog.setCompany(company.getId());
                objCompanyCustomfieldAccessLog.setActiveUseBadges(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield01(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield02(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield03(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield04(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield05(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield06(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield07(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield08(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield09(false);
                objCompanyCustomfieldAccessLog.setActiveCustomfield10(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield01(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield02(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield03(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield04(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield05(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield06(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield07(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield08(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield09(false);
                objCompanyCustomfieldAccessLog.setRequieredCustomfield10(false);
                objCompanyCustomfieldAccessLog.setNameCustomfield01("");
                objCompanyCustomfieldAccessLog.setNameCustomfield02("");
                objCompanyCustomfieldAccessLog.setNameCustomfield03("");
                objCompanyCustomfieldAccessLog.setNameCustomfield04("");
                objCompanyCustomfieldAccessLog.setNameCustomfield05("");
                objCompanyCustomfieldAccessLog.setNameCustomfield06("");
                objCompanyCustomfieldAccessLog.setNameCustomfield07("");
                objCompanyCustomfieldAccessLog.setNameCustomfield08("");
                objCompanyCustomfieldAccessLog.setNameCustomfield09("");
                objCompanyCustomfieldAccessLog.setNameCustomfield10("");
            return controllerCompanyCustomfieldAccessLog.save(objCompanyCustomfieldAccessLog);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    
    
    private CompanyMailing createBasicCompanyMailing(Company company) throws Exception{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/"+company.getObjLanguages().getInitials()+".properties").openStream());
            CompanyMailing obj = new CompanyMailing();
                obj.setCompany(company.getId());
                obj.setUser(language.getProperty("companyMailingData.user"));
                obj.setPassword(language.getProperty("companyMailingData.password"));
                obj.setPort(Integer.parseInt(language.getProperty("companyMailingData.port")));
                obj.setStarttls(language.getProperty("companyMailingData.starttls").equals("1"));
                obj.setAuth(language.getProperty("companyMailingData.auth").equals("1"));
                obj.setHost(language.getProperty("companyMailingData.host"));
                obj.setMailVisitSubject(language.getProperty("companyMailingData.mailVisitSubject"));
                obj.setMailVisitMessage(language.getProperty("companyMailingData.mailVisitMessage"));
                obj.setMailAppointmentSubject(language.getProperty("companyMailingData.mailAppointmentSubject"));
                obj.setMailAppointmentMessage(language.getProperty("companyMailingData.mailAppointmentMessage"));
                obj = controllerCompanyMailing.save(obj);
                obj = controllerCompanyMailing.getRepository().findById(obj.getId()).get();
                if(obj.getId()!=0){
                    MailerBase mailer = new MailerBase(obj,Element.getUI());
                    mailer.sendCompanyWelcome(company);
                }
                return obj;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    private CompanyMessageSMS createBasicCompanyMessageSMS(Company company) throws Exception{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/"+company.getObjLanguages().getInitials()+".properties").openStream());
            CompanyMessageSMS obj = new CompanyMessageSMS();
                obj.setCompany(company.getId());
                obj.setAccount(language.getProperty("companyMessageSmsData.account"));
                obj.setAppointmentMessage(language.getProperty("companyMessageSmsData.appointmentMessage"));
                obj.setAuthToken(language.getProperty("companyMessageSmsData.authToken"));
                obj.setPhone(language.getProperty("companyMessageSmsData.phone"));
                obj.setCheckInMessage(language.getProperty("companyMessageSmsData.checkInMessage"));
                
                obj = controllerCompanyMessageSMS.save(obj);
                return obj;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    private User createBasicUser(Company company) throws Exception{
        try{
            User obj = new User();
                obj.setAcceptEULA(false);
                obj.setActive(true);
                obj.setChangePassword(true);
                obj.setCompany(company.getId());
                obj.setEmail(company.getContactEmail());
                obj.setCellPhone("");
                obj.setLanguage(company.getCompanyLanguage());
                obj.setName(company.getContactFirstName()+" "+company.getContactLastName());
                obj.setNickname(obj.getName());
                obj.setUserGroup(3);
                obj.setPassword(Utils.encryptMD5(obj.getNickname()));
                obj = controllerUser.save(obj);
                obj = controllerUser.getRepository().findById(obj.getId()).get();
                if(obj.getId()!=0){
                    MailerBase mailer = new MailerBase(company.getListCompanyMailings().get(0),Element.getUI());
                    mailer.sendMessageUserNew(obj);
                }
                return obj;
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
