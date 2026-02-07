package com.tiamex.visitorTracking.view.admin.appointment;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Appointment;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.DateTimeField;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextArea;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter.Options;

/** @author cerimice **/
public final class AppointmentModalDlg extends TemplateModalDlg{
    
    private long visitorId;
    private CheckBox active;
    private DateTimeField appointmentDate;
    private TextField subject;
    private TextField visitorName;
    private TextField visitorEmail;
    private TextField visitorPhone;
    private TextArea note;
    
    private TextField customfield01;
    private TextField customfield02;
    private TextField customfield03;
    private TextField customfield04;
    private TextField customfield05;
    private TextField customfield06;
    private TextField customfield07;
    private TextField customfield08;
    private TextField customfield09;
    private TextField customfield10;
    
    public AppointmentModalDlg(){
        visitorId = 0;
        this.initDlg();
    }
    
    public AppointmentModalDlg(long id){
        visitorId = 0;
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        Options options = new Options();
            options.setBlocks(3,3,4);
            options.setDelimiters("-","-");
            options.setNumericOnly(true);
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        active = new CheckBox();
            active.setValue(true);
        appointmentDate = new DateTimeField();
            Element.cfgComponent(appointmentDate,language.getProperty("appointmentModalDlg.textfieldAppointmentDate"));
            appointmentDate.setDateFormat(language.getProperty("generalOptions.formatDateTime"));
            appointmentDate.setValue(Utils.getEspecificTimeZone(ui.getTimeZone()).withHour(0).withMinute(0).withSecond(0));
        subject = new TextField();
            Element.cfgComponent(subject,language.getProperty("appointmentModalDlg.textfieldSubject"));
            subject.setRequiredIndicatorVisible(true);
        visitorName = new TextField();
            Element.cfgComponent(visitorName,language.getProperty("appointmentModalDlg.textfieldVisitorName"));
            visitorName.setRequiredIndicatorVisible(true);
        visitorEmail = new TextField();
            Element.cfgComponent(visitorEmail,language.getProperty("appointmentModalDlg.textfieldVisitorEmail"));
            visitorEmail.setRequiredIndicatorVisible(true);
        visitorPhone = new TextField();
            Element.cfgComponent(visitorPhone,language.getProperty("appointmentModalDlg.textfieldVisitorPhone"));
            new CustomStringBlockFormatter(options).extend(visitorPhone);
        note = new TextArea();
            Element.cfgComponent(note,language.getProperty("appointmentModalDlg.textfieldNote"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(appointmentDate);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(subject);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(visitorName);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(visitorEmail);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(visitorPhone);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(note);
        
        CompanyCustomfield cc = ui.getCompany().getListCompanyCustomfieldAccessLogs().get(0);
        customfield01 = new TextField(); Element.cfgComponent(customfield01,cc.getNameCustomfield01()); customfield01.setRequiredIndicatorVisible(cc.isRequieredCustomfield01());
        customfield02 = new TextField(); Element.cfgComponent(customfield02,cc.getNameCustomfield02()); customfield02.setRequiredIndicatorVisible(cc.isRequieredCustomfield02());
        customfield03 = new TextField(); Element.cfgComponent(customfield03,cc.getNameCustomfield03()); customfield03.setRequiredIndicatorVisible(cc.isRequieredCustomfield03());
        customfield04 = new TextField(); Element.cfgComponent(customfield04,cc.getNameCustomfield04()); customfield04.setRequiredIndicatorVisible(cc.isRequieredCustomfield04());
        customfield05 = new TextField(); Element.cfgComponent(customfield05,cc.getNameCustomfield05()); customfield05.setRequiredIndicatorVisible(cc.isRequieredCustomfield05());
        customfield06 = new TextField(); Element.cfgComponent(customfield06,cc.getNameCustomfield06()); customfield06.setRequiredIndicatorVisible(cc.isRequieredCustomfield06());
        customfield07 = new TextField(); Element.cfgComponent(customfield07,cc.getNameCustomfield07()); customfield07.setRequiredIndicatorVisible(cc.isRequieredCustomfield07());
        customfield08 = new TextField(); Element.cfgComponent(customfield08,cc.getNameCustomfield08()); customfield08.setRequiredIndicatorVisible(cc.isRequieredCustomfield08());
        customfield09 = new TextField(); Element.cfgComponent(customfield09,cc.getNameCustomfield09()); customfield09.setRequiredIndicatorVisible(cc.isRequieredCustomfield09());
        customfield10 = new TextField(); Element.cfgComponent(customfield10,cc.getNameCustomfield10()); customfield10.setRequiredIndicatorVisible(cc.isRequieredCustomfield10());
        ResponsiveRow row2 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row2,true,true);
            if(cc.isActiveCustomfield01()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield01);}
            if(cc.isActiveCustomfield02()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield02);}
            if(cc.isActiveCustomfield03()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield03);}
            if(cc.isActiveCustomfield04()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield04);}
            if(cc.isActiveCustomfield05()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield05);}
            if(cc.isActiveCustomfield06()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield06);}
            if(cc.isActiveCustomfield07()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield07);}
            if(cc.isActiveCustomfield08()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield08);}
            if(cc.isActiveCustomfield09()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield09);}
            if(cc.isActiveCustomfield10()){row2.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield10);}
        
        try{
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("appointmentModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            Appointment obj = ui.getControllerAppointment().getRepository().findById(id).get();
                this.id = obj.getId();
                active.setValue(obj.isActive());
                appointmentDate.setValue(Utils.getLocalDateTimeUniversalZone(obj.getAppointmentDate(),Utils.UNIVERSAL,ui.getTimeZone()));
                subject.setValue(obj.getSubject());
                visitorId = obj.getVisitorId();
                visitorName.setValue(obj.getVisitorName());
                visitorEmail.setValue(obj.getVisitorEmail());
                visitorPhone.setValue(obj.getVisitorPhone());
                note.setValue(obj.getNote());
                customfield01.setValue(obj.getCustomField01());
                customfield02.setValue(obj.getCustomField02());
                customfield03.setValue(obj.getCustomField03());
                customfield04.setValue(obj.getCustomField04());
                customfield05.setValue(obj.getCustomField05());
                customfield06.setValue(obj.getCustomField06());
                customfield07.setValue(obj.getCustomField07());
                customfield08.setValue(obj.getCustomField08());
                customfield09.setValue(obj.getCustomField09());
                customfield10.setValue(obj.getCustomField10());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Appointment obj = new Appointment();
                obj.setId(this.id);
                obj.setActive(active.getValue());
                obj.setAppointmentDate(Utils.getLocalDateTimeUniversalZone(appointmentDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL));
                obj.setCompany(ui.getCompany().getId());
                obj.setCreationDate(Utils.getDateUniversal());
                obj.setHost(ui.getHost().getId());
                obj.setSubject(subject.getValue());
                obj.setVisitorId(visitorId);
                obj.setVisitorName(visitorName.getValue());
                obj.setVisitorEmail(visitorEmail.getValue());
                obj.setVisitorPhone(visitorPhone.getValue());
                obj.setNote(note.getValue());
                obj.setCustomField01(customfield01.getValue());
                obj.setCustomField02(customfield02.getValue());
                obj.setCustomField03(customfield03.getValue());
                obj.setCustomField04(customfield04.getValue());
                obj.setCustomField05(customfield05.getValue());
                obj.setCustomField06(customfield06.getValue());
                obj.setCustomField07(customfield07.getValue());
                obj.setCustomField08(customfield08.getValue());
                obj.setCustomField09(customfield09.getValue());
                obj.setCustomField10(customfield10.getValue());
            obj = ui.getControllerAppointment().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("appointmentModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                
                /* Send email appointment */
                if(!obj.getVisitorEmail().isEmpty()){
                    try{
                        ui.getControllerAppointment().sendAppointmentEmail(ui,obj);
                    }catch(Exception ex){
                        Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), "Error to send appointment email => {0}", ex.getMessage());
                    }
                }
                
                /* Send sms appointment */
                if(!obj.getVisitorPhone().isEmpty()){
                    try{
                        ui.getControllerAppointment().sendAppointmentMessageSMS(ui,obj);
                    }catch(Exception ex){
                        Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), "Error to send appointment SMS => {0}", ex.getMessage());
                    }
                }
                ui.getFactoryView().getMainPanelHost().setMainContent(ui.getFactoryView().getAppointmentDlg());
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanelHost().setMainContent(ui.getFactoryView().getAppointmentDlg());
    }
}
