package com.tiamex.visitorTracking.view.admin;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyMessageSMS;
import com.tiamex.visitorTracking.senderSMS.SenderSMS;
import com.tiamex.visitorTracking.senderSMS.TiamexSMS;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TabSheet;
import com.vaadin.ui.TextArea;
import com.vaadin.ui.TextField;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/

public final class CompanyMessageSmsModalDlg extends TemplateModalDlg{
    
    private TextField account;
    private TextField authToken;
    private TextField phone;
    private Button test;
    
    private TextArea appointmentMessage;
    private TextArea checkInMessage;
    
    private Button testSMS;
    
    private TabSheet tabs;
    
    public CompanyMessageSmsModalDlg(Company company){
        initDlg();
        loadData(company.getListCompanyMailings().get(0).getId());
    }
    
    private void initDlg(){
        
        account = new TextField();
            Element.cfgComponent(account,language.getProperty("companyMessageSmsModalDlg.textfieldUser"));
            account.setRequiredIndicatorVisible(true);
        authToken = new TextField();
            Element.cfgComponent(authToken,language.getProperty("companyMessageSmsModalDlg.textfielAuthToken"));
            authToken.setRequiredIndicatorVisible(true);
        phone = new TextField();
            Element.cfgComponent(phone,language.getProperty("companyMessageSmsModalDlg.textfieldPhone"));
            phone.setRequiredIndicatorVisible(true);
        test = new Button(language.getProperty("companyMessageSmsModalDlg.buttonTest"));
            Element.cfgComponent(test);
            test.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            test.addClickListener(event -> {eventButtonTest();});
        ResponsiveLayout dataMailer = new ResponsiveLayout();
            Element.cfgLayoutComponent(dataMailer);
            ResponsiveRow rowDataMailer = dataMailer.addRow().withAlignment(Alignment.TOP_RIGHT);
                Element.cfgLayoutComponent(rowDataMailer,true,false);
                //rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(account);
                //rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(authToken);
                //rowDataMailer.addColumn().withDisplayRules(12,12,12,12).withComponent(phone);
                rowDataMailer.addColumn().withDisplayRules(12,6,4,3).withComponent(test);
        
        appointmentMessage = new TextArea();
            Element.cfgComponent(appointmentMessage,language.getProperty("companyMessageSmsModalDlg.textareaAppointmentMessage"));
            appointmentMessage.setRequiredIndicatorVisible(true);
        ResponsiveLayout mailAppointment = new ResponsiveLayout();
            Element.cfgLayoutComponent(mailAppointment);
            ResponsiveRow rowMailAppointment = mailAppointment.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(rowMailAppointment,true,false);
                rowMailAppointment.addColumn().withDisplayRules(12,12,12,12).withComponent(appointmentMessage);
        
        checkInMessage = new TextArea();
            Element.cfgComponent(checkInMessage,language.getProperty("companyMessageSmsModalDlg.textareaCheckInMessage"));
            checkInMessage.setRequiredIndicatorVisible(true);
        ResponsiveLayout mailVisit = new ResponsiveLayout();
            Element.cfgLayoutComponent(mailVisit);
            ResponsiveRow rowMailVisit = mailVisit.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(rowMailVisit,true,false);
                rowMailVisit.addColumn().withDisplayRules(12,12,12,12).withComponent(checkInMessage);
                
        tabs = new TabSheet();
            Element.cfgComponent(tabs);
            tabs.addTab(dataMailer,language.getProperty("companyMessageSmsModalDlg.dataSenderSMS"));
            tabs.addTab(mailAppointment,language.getProperty("companyMessageSmsModalDlg.dataAppointmentMessage"));
            tabs.addTab(mailVisit,language.getProperty("companyMessageSmsModalDlg.dataCheckInMessage"));
        
        contentLayout.addComponent(tabs);
        setCaption(language.getProperty("companyMessageSmsModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            CompanyMessageSMS obj = ui.getControllerCompanyMessageSMS().getRepository().findById(id).get();
            this.id=obj.getId();
            account.setValue(obj.getAccount());
            authToken.setValue(obj.getAuthToken());
            phone.setValue(obj.getPhone());
            appointmentMessage.setValue(obj.getAppointmentMessage());
            checkInMessage.setValue(obj.getCheckInMessage());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void buttonAcceptEvent(){
        try{
            CompanyMessageSMS obj = new CompanyMessageSMS();
                obj.setId(this.id);
                obj.setCompany(ui.getCompany().getId());
                obj.setAccount(account.getValue());
                obj.setAuthToken(authToken.getValue());
                obj.setPhone(phone.getValue());
                obj.setAppointmentMessage(appointmentMessage.getValue());
                obj.setCheckInMessage(checkInMessage.getValue());
            obj = ui.getControllerCompanyMessageSMS().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("companyMessageSmsModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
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
            CompanyMessageSMS obj = new CompanyMessageSMS();
                obj.setId(id);
                obj.setAccount(account.getValue());
                obj.setAuthToken(authToken.getValue());
                obj.setPhone(phone.getValue());
                obj.setAppointmentMessage(appointmentMessage.getValue());
                obj.setCheckInMessage(checkInMessage.getValue());
            if(ui.getControllerCompanyMessageSMS().sendTestMessage(ui.getUser().getCellPhone(),language.getProperty("companyMessageSmsModalDlg.testMessage"))){
                Element.makeNotification(language.getProperty("companyMessageSmsModalDlg.testMessageNotificacion"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
            }
        }catch(Exception ex){
            Element.makeNotification(ex.getMessage(),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
}
