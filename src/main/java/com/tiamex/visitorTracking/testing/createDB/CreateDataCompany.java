package com.tiamex.visitorTracking.testing.createDB;

import com.tiamex.visitorTracking.controller.ControllerBadge;
import com.tiamex.visitorTracking.controller.ControllerCompany;
import com.tiamex.visitorTracking.controller.ControllerCompanyCustomfield;
import com.tiamex.visitorTracking.controller.ControllerCompanyCustomfieldVisitor;
import com.tiamex.visitorTracking.controller.ControllerCompanyMailing;
import com.tiamex.visitorTracking.controller.ControllerDevice;
import com.tiamex.visitorTracking.controller.ControllerLocation;
import com.tiamex.visitorTracking.controller.ControllerUser;
import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfieldVisitor;
import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.persistence.model.Device;
import com.tiamex.visitorTracking.persistence.model.Location;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.utils.Utils;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/** @author cerimice **/

@Component
public class CreateDataCompany{
    @Autowired ControllerUser controllerUser;
    @Autowired ControllerCompany controllerCompany;
    @Autowired ControllerLocation controllerLocation;
    @Autowired ControllerCompanyMailing controllerCompanyMailing;
    @Autowired ControllerCompanyCustomfieldVisitor controllerCompanyCustomfieldVisitor;
    @Autowired ControllerCompanyCustomfield controllerCompanyCustomfieldAccessLog;
    @Autowired ControllerDevice controllerDevice;
    @Autowired ControllerBadge controllerBadge;
    
    public boolean createDataTable() throws Exception{
        try{
            Company objCompany = new Company();
                objCompany.setActive(true);
                objCompany.setCompanyAddress("Conocido");
                objCompany.setCompanyCity("Cuernavaca");
                objCompany.setCompanyCountry("Mexico");
                objCompany.setCompanyCountryCode(52);
                objCompany.setCompanyLanguage(1);
                objCompany.setCompanyName("Tiamex");
                objCompany.setCompanyPhone("7770000000");
                objCompany.setCompanyState("Morelos");
                objCompany.setCompanyWebsite("");
                objCompany.setCompanyZipCode("62743");
                objCompany.setContactAdress("Conocido");
                objCompany.setContactCity("Cuernavca");
                objCompany.setContactCountry("Mexico");
                objCompany.setContactEmail("cerimice@tiamex.com.mx");
                objCompany.setContactFirstName("Cesar");
                objCompany.setContactLastName("Minauro");
                objCompany.setContactNote("");
                objCompany.setContactPhone("7770000000");
                objCompany.setContactMovilPhone("7770000000");
                objCompany.setContactState("Morelos");
                objCompany.setContactZipCode("62743");
            objCompany = controllerCompany.getRepository().save(objCompany);
            
            CompanyMailing objCompanyMailing = new CompanyMailing();
                objCompanyMailing.setAuth(true);
                objCompanyMailing.setCompany(objCompany.getId());
                objCompanyMailing.setHost("mail.tiamex.com.mx");
                objCompanyMailing.setMailAppointmentMessage("mail appointment message");
                objCompanyMailing.setMailAppointmentSubject("mail appointment subject");
                objCompanyMailing.setMailVisitMessage("main visit message");
                objCompanyMailing.setMailVisitSubject("main visit subject");
                objCompanyMailing.setPassword("Pruebas.2018.Tiamex");
                objCompanyMailing.setPort(587);
                objCompanyMailing.setStarttls(true);
                objCompanyMailing.setUser("pruebas@tiamex.com.mx");
            objCompanyMailing = controllerCompanyMailing.getRepository().save(objCompanyMailing);
            
            CompanyCustomfieldVisitor objCompanyCustomfieldVisitor = new CompanyCustomfieldVisitor();
                objCompanyCustomfieldVisitor.setCompany(objCompany.getId());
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
            objCompanyCustomfieldVisitor = controllerCompanyCustomfieldVisitor.save(objCompanyCustomfieldVisitor);
            
            CompanyCustomfield objCompanyCustomfieldAccessLog = new CompanyCustomfield();
                objCompanyCustomfieldAccessLog.setCompany(objCompany.getId());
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
            objCompanyCustomfieldAccessLog = controllerCompanyCustomfieldAccessLog.save(objCompanyCustomfieldAccessLog);            
            
            User objUser = new User();
                objUser.setAcceptEULA(true);
                objUser.setActive(true);
                objUser.setChangePassword(false);
                objUser.setCompany(objCompany.getId());
                objUser.setEmail("cerimice@gmail.com");
                objUser.setCellPhone("7773277058");
                objUser.setLanguage(1);
                objUser.setName("Cesar Minauro");
                objUser.setNickname("cerimice");
                objUser.setPassword(Utils.encryptMD5("Cerimice1"));
                objUser.setUserGroup(1);
            objUser = controllerUser.getRepository().save(objUser);
            
            Location objLocation = new Location();
                objLocation.setCompany(objCompany.getId());
                objLocation.setDescription("Location 1");
                objLocation.setName("Location 1");
                objLocation.setActive(true);
            objLocation = controllerLocation.save(objLocation);
            
            objLocation = new Location();
                objLocation.setCompany(objCompany.getId());
                objLocation.setDescription("Location 2");
                objLocation.setName("Location 2");
                objLocation.setActive(true);
            objLocation = controllerLocation.save(objLocation);
            
            Device objDevice = new Device();
                objDevice.setCompany(objCompany.getId());
                objDevice.setActive(true);
                objDevice.setAssigned(false);
                objDevice.setDeviceCode("");
                objDevice.setDeviceId("");
                objDevice.setLocation("Location 1");
                objDevice.setManufacturer("");
                objDevice.setModel("");
                objDevice.setName("Device 1");
            objDevice = controllerDevice.getRepository().save(objDevice);
            
            objDevice = new Device();
                objDevice.setCompany(objCompany.getId());
                objDevice.setActive(true);
                objDevice.setAssigned(false);
                objDevice.setDeviceCode("");
                objDevice.setDeviceId("");
                objDevice.setLocation("Location 2");
                objDevice.setManufacturer("");
                objDevice.setModel("");
                objDevice.setName("Device 2");
            objDevice = controllerDevice.getRepository().save(objDevice);
            
            Badge objBadge = new Badge();
                objBadge.setCompany(objCompany.getId());
                objBadge.setActive(true);
                objBadge.setAvailable(false);
                objBadge.setName("---");
            objBadge = controllerBadge.getRepository().save(objBadge);
            
            objBadge = new Badge();
                objBadge.setCompany(objCompany.getId());
                objBadge.setActive(true);
                objBadge.setAvailable(false);
                objBadge.setName("Badge 1");
            objBadge = controllerBadge.getRepository().save(objBadge);
            
            createDataTable2();
            
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataCompany.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    public boolean deleteCompany(long id){
        try{
            controllerCompany.getRepository().delete(controllerCompany.getRepository().getOne(id));
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataCompany.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    private boolean createDataTable2() throws Exception{
        try{
            Company objCompany = new Company();
                objCompany.setActive(true);
                objCompany.setCompanyAddress("Queretaro");
                objCompany.setCompanyCity("Queretaro");
                objCompany.setCompanyCountry("Mexico");
                objCompany.setCompanyCountryCode(52);
                objCompany.setCompanyLanguage(2);
                objCompany.setCompanyName("VTGIQ Mexico");
                objCompany.setCompanyPhone("0000000000");
                objCompany.setCompanyState("Queretaro");
                objCompany.setCompanyWebsite("");
                objCompany.setCompanyZipCode("76230");
                objCompany.setContactAdress("Queretaro");
                objCompany.setContactCity("Queretaro");
                objCompany.setContactCountry("Mexico");
                objCompany.setContactEmail("mdiaz@rtdiq.com");
                objCompany.setContactFirstName("Mauricio");
                objCompany.setContactLastName("Diaz");
                objCompany.setContactNote("Admin");
                objCompany.setContactPhone("442-109-0450");
                objCompany.setContactMovilPhone("442-109-0450");
                objCompany.setContactState("Queretaro");
                objCompany.setContactZipCode("62743");
            objCompany = controllerCompany.getRepository().save(objCompany);
            
            CompanyMailing objCompanyMailing = new CompanyMailing();
                objCompanyMailing.setAuth(true);
                objCompanyMailing.setCompany(objCompany.getId());
                objCompanyMailing.setHost("mail.tiamex.com.mx");
                objCompanyMailing.setMailAppointmentMessage("mail appointment message");
                objCompanyMailing.setMailAppointmentSubject("mail appointment subject");
                objCompanyMailing.setMailVisitMessage("main visit message");
                objCompanyMailing.setMailVisitSubject("main visit subject");
                objCompanyMailing.setPassword("Pruebas.2018.Tiamex");
                objCompanyMailing.setPort(587);
                objCompanyMailing.setStarttls(true);
                objCompanyMailing.setUser("pruebas@tiamex.com.mx");
            objCompanyMailing = controllerCompanyMailing.getRepository().save(objCompanyMailing);
            
            CompanyCustomfieldVisitor objCompanyCustomfieldVisitor = new CompanyCustomfieldVisitor();
                objCompanyCustomfieldVisitor.setCompany(objCompany.getId());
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
            objCompanyCustomfieldVisitor = controllerCompanyCustomfieldVisitor.save(objCompanyCustomfieldVisitor);
            
            CompanyCustomfield objCompanyCustomfieldAccessLog = new CompanyCustomfield();
                objCompanyCustomfieldAccessLog.setCompany(objCompany.getId());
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
            objCompanyCustomfieldAccessLog = controllerCompanyCustomfieldAccessLog.save(objCompanyCustomfieldAccessLog);            
            
            User objUser = new User();
                objUser.setAcceptEULA(true);
                objUser.setActive(true);
                objUser.setChangePassword(false);
                objUser.setCompany(objCompany.getId());
                objUser.setEmail("mdiaz@rtdiq.com");
                objUser.setCellPhone("442-109-0450");
                objUser.setLanguage(2);
                objUser.setName("Mauricio Diaz");
                objUser.setNickname("Mauricio Diaz");
                objUser.setPassword(Utils.encryptMD5("Mauricio Diaz"));
                objUser.setUserGroup(1);
            objUser = controllerUser.getRepository().save(objUser);
            
            Badge objBadge = new Badge();
                objBadge.setCompany(objCompany.getId());
                objBadge.setActive(true);
                objBadge.setAvailable(false);
                objBadge.setName("Gafete 1");
            objBadge = controllerBadge.getRepository().save(objBadge);
            
            objBadge = new Badge();
                objBadge.setCompany(objCompany.getId());
                objBadge.setActive(true);
                objBadge.setAvailable(false);
                objBadge.setName("Gafete 2");
            objBadge = controllerBadge.getRepository().save(objBadge);
            return true;
        }catch (Exception ex){
            Logger.getLogger(CreateDataCompany.class.getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
}
