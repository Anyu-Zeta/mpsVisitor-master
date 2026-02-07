package com.tiamex.visitorTracking.mailer;

import com.tiamex.visitorTracking.VisitorTrackingApplication;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.persistence.model.Appointment;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.persistence.model.Credential;
import com.tiamex.visitorTracking.persistence.model.Host;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.report.base.pdf.CredentialReportPDF;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;
import javax.mail.MessagingException;

/** @author cerimice **/

public class MailerBase{
    
    private final Mailer mailer;
    private final VisitorTrackingUI ui;
    private final String basicTemplate;
    
    public MailerBase(VisitorTrackingUI ui){
        mailer = new Mailer();
        basicTemplate = loadingBasicTemplate();
        this.ui = ui;
    }
    
    public MailerBase(CompanyMailing companyMailing,VisitorTrackingUI ui){
        mailer = new Mailer(companyMailing);
        basicTemplate = loadingBasicTemplate();
        this.ui = ui;
    }
    
    private String loadingBasicTemplate(){
        String template = "";
        try{
            String cadena;
            File fileBasicTemplate = new File(VisitorTrackingApplication.getBaseDir()+"/templates/mailer/baseTemplate.html");
            BufferedReader b = new BufferedReader(new FileReader(fileBasicTemplate));
            while((cadena = b.readLine()) != null){template += cadena;}
            b.close();
        }catch(IOException ex){
            template = "";
        }
        if(ui != null){
            template = template.replace(":url",ui.getURL());
        }
        return template;
    }
    
    public boolean sendCompanyWelcome(Company company) throws MessagingException,IOException,Exception{
        try{
            Properties language = new Properties();
            language.load(getClass().getResource("/language/"+company.getObjLanguages().getInitials()+".properties").openStream());
            
            String cadena;
            String message = "";
            File fileBasicTemplate = new File(VisitorTrackingApplication.getBaseDir()+"/templates/mailer/"+language.getProperty("generalOptions.nameLanguage")+"/welcomeCompany.html");
            BufferedReader b = new BufferedReader(new FileReader(fileBasicTemplate));
            while ((cadena = b.readLine()) != null){message += cadena;}
            b.close();
            
            message += language.getProperty("mailBase.sendMessageCompanyWelcome");

            message = message.replace(":companyName",company.getCompanyName());
            message = message.replace(":companyContact",company.getContactFullName());

            message = basicTemplate.replace(":message",message);

            message = message.replace(":titleMessage",language.getProperty("mailBase.sendMessageCompanyWelcomeTitle"));
            
            if(message.contains("null")) message = message.replace("null","");

            return mailer.sendMail(company.getContactEmail(),"","",language.getProperty("mailBase.sendMessageCompanyWelcomeTitle"),message,null);
        } catch (MessagingException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    public boolean sendMessageUserNew(User user) throws MessagingException, FileNotFoundException, IOException{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/" +user.getObjLanguage().getInitials() + ".properties").openStream());
            
            String cadena;
            String message = "";
            File fileBasicTemplate = new File(VisitorTrackingApplication.getBaseDir() + "/templates/mailer/" + language.getProperty("generalOptions.nameLanguage") + "/newUser.html");
            BufferedReader b = new BufferedReader(new FileReader(fileBasicTemplate));
            while ((cadena = b.readLine()) != null){message += cadena;}
            b.close();
            
            message = message.replace(":contact",user.getName());
            message = message.replace(":user",user.getEmail());
            message = message.replace(":password",user.getNickname());
            message = basicTemplate.replace(":message",message);
            message = message.replace(":titleMessage",language.getProperty("mailBase.sendMessageUserNewTitle"));
            message = message.replaceAll(":url",ui.getURL());
            
            return mailer.sendMail(user.getEmail(),"","",language.getProperty("mailBase.sendMessageUserNewTitle"),message,null);
        }catch(MessagingException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    public boolean sendMessageHostNew(Host host,String password) throws MessagingException, FileNotFoundException, IOException{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/" +host.getObjLanguage().getInitials() + ".properties").openStream());
            
            String cadena;
            String message = "";
            File fileBasicTemplate = new File(VisitorTrackingApplication.getBaseDir() + "/templates/mailer/" + language.getProperty("generalOptions.nameLanguage") + "/newHost.html");
            BufferedReader b = new BufferedReader(new FileReader(fileBasicTemplate));
            while ((cadena = b.readLine()) != null){message += cadena;}
            b.close();
            
            message = message.replace(":contact",host.getName());
            message = message.replace(":user",host.getEmail());
            message = message.replace(":password",password);
            message = basicTemplate.replace(":message",message);
            message = message.replace(":titleMessage",language.getProperty("mailBase.sendMessageHostNewTitle"));
            message = message.replaceAll(":url",ui.getURL());
            message = message.replaceAll(":idCompany",host.getCompany()+"");
            
            return mailer.sendMail(host.getEmail(),"","",language.getProperty("mailBase.sendMessageHostNewTitle"),message,null);
        }catch(MessagingException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    public boolean sendMessageUserRestorePassword(User user) throws MessagingException, IOException{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/" +user.getObjLanguage().getInitials() + ".properties").openStream());
            
            String cadena;
            String message = "";
            File fileBasicTemplate = new File(VisitorTrackingApplication.getBaseDir() + "/templates/mailer/" + language.getProperty("generalOptions.nameLanguage") + "/userRestorePassword.html");
            BufferedReader b = new BufferedReader(new FileReader(fileBasicTemplate));
            while ((cadena = b.readLine()) != null){message += cadena;}
            b.close();
            
            message = message.replace(":nickname",user.getNickname());
            message = message.replace(":user",user.getEmail());
            message = message.replace(":password",user.getNickname());
            
            message = basicTemplate.replace(":message",message);
            
            message = message.replace(":titleMessage",language.getProperty("mailBase.sendMessageUserRestoreTitle"));
            message = message.replaceAll(":url",ui.getURL());

            return mailer.sendMail(user.getEmail(),"","",language.getProperty("mailBase.sendMessageUserRestoreTitle"),message,null);
        }catch(MessagingException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    public boolean sendMessageHostRestorePassword(Host host,String password) throws MessagingException, IOException{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/" +host.getObjLanguage().getInitials() + ".properties").openStream());
            
            String cadena;
            String message = "";
            File fileBasicTemplate = new File(VisitorTrackingApplication.getBaseDir() + "/templates/mailer/" + language.getProperty("generalOptions.nameLanguage") + "/hostRestorePassword.html");
            BufferedReader b = new BufferedReader(new FileReader(fileBasicTemplate));
            while ((cadena = b.readLine()) != null){message += cadena;}
            b.close();
            
            message = message.replace(":name",host.getName());
            message = message.replace(":user",host.getEmail());
            message = message.replace(":password",password);
            
            message = basicTemplate.replace(":message",message);
            
            message = message.replace(":titleMessage",language.getProperty("mailBase.sendMessageHostRestoreTitle"));
            message = message.replaceAll(":url",ui.getURL());
            message = message.replaceAll(":idCompany",host.getCompany()+"");

            return mailer.sendMail(host.getEmail(),"","",language.getProperty("mailBase.sendMessageHostRestoreTitle"),message,null);
        }catch(MessagingException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    public boolean sendCheckInMessage(AccessLog accessLog,Host host,String timeZone) throws MessagingException,IOException,Exception{
        Properties language = new Properties();
            language.load(getClass().getResource("/language/" +host.getObjLanguage().getInitials() + ".properties").openStream());
            
        if(accessLog.getHostId() <= 0){return false;}
        if(host.getCellPhone().isEmpty()){return false;}
        
        CompanyMailing companyMailing = mailer.getCompanyMailing();
        String message = companyMailing.getMailVisitMessage();
            message = replaceMessageTags(language,message,accessLog,timeZone);
            message = basicTemplate.replace(":message",message);
            message = message.replace(":hostName",accessLog.getHostName());
            message = message.replace(":visitorName",accessLog.getVisitorName());
            message = message.replace(":titleMessage",companyMailing.getMailVisitSubject());
        return mailer.sendMail(host.getEmail(),"","",companyMailing.getMailVisitSubject(),message,null);
    }
    
    public boolean sendAppointmentMessage(Appointment objAppointment,Properties language,String timeZone) throws MessagingException,IOException,Exception{
        Appointment appointment = ui.getControllerAppointment().getRepository().getOne(objAppointment.getId());
        if(appointment.getVisitorEmail().isEmpty()){return false;} //Si hay correo se evita el envio y el procesamiento
        CompanyMailing objCompanyMailing = mailer.getCompanyMailing();
        String message = objCompanyMailing.getMailAppointmentMessage();
        message = replaceMessageTags(language,message,appointment,timeZone);
        message = basicTemplate.replace(":message",message);
        message = message.replace(":titleMessage",objCompanyMailing.getMailAppointmentSubject());
        message = message.replaceAll(":url",ui.getURL());
        return mailer.sendMail(appointment.getVisitorEmail(),"","",objCompanyMailing.getMailAppointmentSubject(),message,null);
    }
    
    public boolean sendCredentialMessage(Credential credential,String timeZone) throws Exception{
        try{
            Properties language = new Properties();
                language.load(getClass().getResource("/language/" +credential.getObjHost().getObjLanguage().getInitials() + ".properties").openStream());
            
            String cadena;
            String message = "";
            File fileBasicTemplate = new File(VisitorTrackingApplication.getBaseDir() + "/templates/mailer/" + language.getProperty("generalOptions.nameLanguage") + "/newCredential.html");
            BufferedReader b = new BufferedReader(new FileReader(fileBasicTemplate));
            while ((cadena = b.readLine()) != null){message += cadena;}
            b.close();
            
            message = message.replace(":credentialName",credential.getName());
            message = message.replace(":idCredential",credential.getId()+"");
            message = message.replace(":hostName",credential.getObjHost().getName());
            message = message.replace(":hostLocation",credential.getObjHost().getObjLocation().getName());
            
            message = basicTemplate.replace(":message",message);
            
            message = message.replace(":titleMessage",language.getProperty("mailBase.sendMessageCredentialTitle"));
            
            List<File> files = new ArrayList();
                files.add(new CredentialReportPDF(credential.getObjHost().getObjCompany(), language, credential).getFile());

            return mailer.sendMail(credential.getEmail(),"","",language.getProperty("mailBase.sendMessageCredentialTitle"),message,files);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    private String replaceMessageTags(Properties language,String message,AccessLog objAccessLog,String timeZone) throws Exception{
        try{
            if(message.contains(":idCompany")) message = message.replaceAll(":idCompany",objAccessLog.getCompany()+"");
            if(message.contains(":visitorName")) message = message.replaceAll(":visitorName",objAccessLog.getVisitorName());
            if(message.contains(":hostName")) message = message.replaceAll(":hostName",objAccessLog.getHostName());
            if(message.contains(":hostLocation")) message = message.replaceAll(":hostLocation",objAccessLog.getHostLocation());
            if(message.contains(":subject")) message = message.replaceAll(":subject",objAccessLog.getSubject());
            if(message.contains(":badge")) message = message.replaceAll(":badge",objAccessLog.getObjBadge().getName());
            if(message.contains(":code")) message = message.replaceAll(":code",objAccessLog.getCode());
            if(message.contains(":customField01")) message = message.replaceAll(":customField01",objAccessLog.getCustomField01());
            if(message.contains(":customField02")) message = message.replaceAll(":customField02",objAccessLog.getCustomField02());
            if(message.contains(":customField03")) message = message.replaceAll(":customField03",objAccessLog.getCustomField03());
            if(message.contains(":customField04")) message = message.replaceAll(":customField04",objAccessLog.getCustomField04());
            if(message.contains(":customField05")) message = message.replaceAll(":customField05",objAccessLog.getCustomField05());
            if(message.contains(":customField06")) message = message.replaceAll(":customField06",objAccessLog.getCustomField06());
            if(message.contains(":customField07")) message = message.replaceAll(":customField07",objAccessLog.getCustomField07());
            if(message.contains(":customField08")) message = message.replaceAll(":customField08",objAccessLog.getCustomField08());
            if(message.contains(":customField09")) message = message.replaceAll(":customField09",objAccessLog.getCustomField09());
            if(message.contains(":customField10")) message = message.replaceAll(":customField10",objAccessLog.getCustomField10());
            
            if(message.contains(":checkIn")) message = message.replaceAll(":checkIn",Utils.getFormatDateTime().format(objAccessLog.getCheckIn(timeZone)));
            return message;
        }catch (Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
    
    private String replaceMessageTags(Properties language,String message,Appointment objAppointment,String timeZone) throws Exception{
        try{
            if(message.contains(":idCompany")) message = message.replaceAll(":idCompany",objAppointment.getCompany()+"");
            if(message.contains(":visitorName")) message = message.replaceAll(":visitorName",objAppointment.getVisitorName());
            if(message.contains(":hostName")) message = message.replaceAll(":hostName",objAppointment.getObjHost().getName());
            if(message.contains(":hostLocation")) message = message.replaceAll(":hostLocation",objAppointment.getObjHost().getObjLocation().getName());
            if(message.contains(":subject")) message = message.replaceAll(":subject",objAppointment.getSubject());
            if(message.contains(":code")) message = message.replaceAll(":code",objAppointment.getCode());
            if(message.contains(":note")) message = message.replaceAll(":note",objAppointment.getNote());
            if(message.contains(":customField01")) message = message.replaceAll(":customField01",objAppointment.getCustomField01());
            if(message.contains(":customField02")) message = message.replaceAll(":customField02",objAppointment.getCustomField02());
            if(message.contains(":customField03")) message = message.replaceAll(":customField03",objAppointment.getCustomField03());
            if(message.contains(":customField04")) message = message.replaceAll(":customField04",objAppointment.getCustomField04());
            if(message.contains(":customField05")) message = message.replaceAll(":customField05",objAppointment.getCustomField05());
            if(message.contains(":customField06")) message = message.replaceAll(":customField06",objAppointment.getCustomField06());
            if(message.contains(":customField07")) message = message.replaceAll(":customField07",objAppointment.getCustomField07());
            if(message.contains(":customField08")) message = message.replaceAll(":customField08",objAppointment.getCustomField08());
            if(message.contains(":customField09")) message = message.replaceAll(":customField09",objAppointment.getCustomField09());
            if(message.contains(":customField10")) message = message.replaceAll(":customField10",objAppointment.getCustomField10());
            
            if(message.contains(":qrcode")){
                String codeQR = "<a target='_blank' href='https://api.qrserver.com/v1/create-qr-code/?size=250x250&data="+objAppointment.getCode()+"'><h1 align='center'>QR</h1></a>";
                message = message.replaceAll(":qrcode",codeQR);
            }
            
            return message;
        }catch (Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.toString());
            throw ex;
        }
    }
}