package com.tiamex.visitorTracking.view.admin;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.mailer.Mailer;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.tiamex.visitorTracking.view.utils.components.IntegerField;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.PasswordField;
import com.vaadin.ui.TabSheet;
import com.vaadin.ui.TextArea;
import com.vaadin.ui.TextField;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/

public final class CompanyMailingModalDlg extends TemplateModalDlg{
    
    private TextField user;
    private PasswordField password;
    private TextField host;
    private IntegerField port;
    private CheckBox startTLS;
    private CheckBox auth;
    private Button test;
    
    private TextField mailAppointmentSubject;
    private TextArea mailAppointmentMessage;
    private TextField mailVisitSubject;
    private TextArea mailVisitMessage;
    
    private TabSheet tabs;
    
    public CompanyMailingModalDlg(Company company){
        initDlg();
        loadData(company.getListCompanyMailings().get(0).getId());
    }
    
    private void initDlg(){
        
        user = new TextField();
            Element.cfgComponent(user,language.getProperty("companyMailingModalDlg.textfieldUser"));
            user.setRequiredIndicatorVisible(true);
        password = new PasswordField();
            Element.cfgComponent(password,language.getProperty("companyMailingModalDlg.passwordfieldPassword"));
            password.setRequiredIndicatorVisible(true);
        host = new TextField();
            Element.cfgComponent(host,language.getProperty("companyMailingModalDlg.textfieldHost"));
            host.setRequiredIndicatorVisible(true);
        port = new IntegerField();
            Element.cfgComponent(port,language.getProperty("companyMailingModalDlg.integerfieldPort"));
            host.setRequiredIndicatorVisible(true);
        startTLS = new CheckBox();
            Element.cfgComponent(startTLS,language.getProperty("companyMailingModalDlg.checkboxStartTLS"));
        auth = new CheckBox();
            Element.cfgComponent(auth,language.getProperty("companyMailingModalDlg.checkboxAuth"));
        test = new Button(language.getProperty("companyMailingModalDlg.buttonTest"));
            Element.cfgComponent(test);
            test.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            test.addClickListener(event -> {eventButtonTest();});
        ResponsiveLayout dataMailer = new ResponsiveLayout();
            Element.cfgLayoutComponent(dataMailer);
            ResponsiveRow rowDataMailer = dataMailer.addRow().withAlignment(Alignment.TOP_RIGHT);
                Element.cfgLayoutComponent(rowDataMailer,true,false);
                rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(user);
                rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(password);
                rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(host);
                rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(startTLS);
                rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(auth);
                rowDataMailer.addColumn().withDisplayRules(12,6,4,3).withComponent(test);
        
        mailAppointmentSubject = new TextField();
            Element.cfgComponent(mailAppointmentSubject,language.getProperty("companyMailingModalDlg.textfieldMailAppointmentSubject"));
            mailAppointmentSubject.setRequiredIndicatorVisible(true);
        mailAppointmentMessage = new TextArea();
            Element.cfgComponent(mailAppointmentMessage,language.getProperty("companyMailingModalDlg.textfieldMailAppointmentMessage"));
            mailAppointmentMessage.setRequiredIndicatorVisible(true);
        ResponsiveLayout mailAppointment = new ResponsiveLayout();
            Element.cfgLayoutComponent(mailAppointment);
            ResponsiveRow rowMailAppointment = mailAppointment.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(rowMailAppointment,true,false);
                rowMailAppointment.addColumn().withDisplayRules(12,12,12,12).withComponent(mailAppointmentSubject);
                rowMailAppointment.addColumn().withDisplayRules(12,12,12,12).withComponent(mailAppointmentMessage);
        
        mailVisitSubject = new TextField();
            Element.cfgComponent(mailVisitSubject,language.getProperty("companyMailingModalDlg.textfieldMailVisitSubject"));
            mailVisitSubject.setRequiredIndicatorVisible(true);
        mailVisitMessage = new TextArea();
            Element.cfgComponent(mailVisitMessage,language.getProperty("companyMailingModalDlg.textfieldMailVisitMessage"));
            mailVisitMessage.setRequiredIndicatorVisible(true);
        ResponsiveLayout mailVisit = new ResponsiveLayout();
            Element.cfgLayoutComponent(mailVisit);
            ResponsiveRow rowMailVisit = mailVisit.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(rowMailVisit,true,false);
                rowMailVisit.addColumn().withDisplayRules(12,12,12,12).withComponent(mailVisitSubject);
                rowMailVisit.addColumn().withDisplayRules(12,12,12,12).withComponent(mailVisitMessage);
                
        tabs = new TabSheet();
            Element.cfgComponent(tabs);
            tabs.addTab(dataMailer,language.getProperty("companyMailingModalDlg.dataMailer"));
            tabs.addTab(mailAppointment,language.getProperty("companyMailingModalDlg.dataAppointment"));
            tabs.addTab(mailVisit,language.getProperty("companyMailingModalDlg.dataVisit"));
        
        contentLayout.addComponent(tabs);
        setCaption(language.getProperty("companyMailingModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            CompanyMailing obj = ui.getControllerCompanyMailing().getRepository().findById(id).get();
            this.id=obj.getId();
            user.setValue(obj.getUser());
            password.setValue(obj.getPassword());
            host.setValue(obj.getHost());
            port.setValue(obj.getPort());
            startTLS.setValue(obj.isStarttls());
            auth.setValue(obj.isAuth());
            mailAppointmentSubject.setValue(obj.getMailAppointmentSubject());
            mailAppointmentMessage.setValue(obj.getMailAppointmentMessage());
            mailVisitSubject.setValue(obj.getMailVisitSubject());
            mailVisitMessage.setValue(obj.getMailVisitMessage());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void buttonAcceptEvent(){
        try{
            CompanyMailing obj = new CompanyMailing();
                obj.setId(id);
                obj.setUser(user.getValue());
                obj.setPassword(password.getValue());
                obj.setHost(host.getValue());
                obj.setPort(port.getIntValue());
                obj.setStarttls(startTLS.getValue());
                obj.setAuth(auth.getValue());
                obj.setCompany(ui.getCompany().getId());
                obj.setMailAppointmentSubject(mailAppointmentSubject.getValue());
                obj.setMailAppointmentMessage(mailAppointmentMessage.getValue());
                obj.setMailVisitSubject(mailVisitSubject.getValue());
                obj.setMailVisitMessage(mailVisitMessage.getValue());
            obj = ui.getControllerCompanyMailing().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("companyMailingModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getAdminDlg());
            }    
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getAdminDlg());
    }
    
    private void eventButtonTest(){
        try{
            CompanyMailing obj = new CompanyMailing();
                obj.setId(id);
                obj.setUser(user.getValue());
                obj.setPassword(password.getValue());
                obj.setHost(host.getValue());
                obj.setPort(port.getIntValue());
                obj.setStarttls(startTLS.getValue());
                obj.setAuth(auth.getValue());
                obj.setCompany(ui.getCompany().getId());
                obj.setMailAppointmentSubject(mailAppointmentSubject.getValue());
                obj.setMailAppointmentMessage(mailVisitMessage.getValue());
                obj.setMailVisitSubject(mailVisitSubject.getValue());
                obj.setMailVisitMessage(mailVisitMessage.getValue());
            Mailer mailer = new Mailer(obj);
            if(mailer.testConnection()){
                Element.makeNotification(language.getProperty("companyMailingModalDlg.testOkMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
            }
        }catch(Exception ex){
            Element.makeNotification(ex.getMessage(),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
}
