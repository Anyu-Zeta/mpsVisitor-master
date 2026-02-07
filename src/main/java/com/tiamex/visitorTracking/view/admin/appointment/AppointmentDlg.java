package com.tiamex.visitorTracking.view.admin.appointment;

import com.tiamex.visitorTracking.persistence.model.Appointment;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.Notification;
import com.vaadin.ui.renderers.DateRenderer;
import com.vaadin.ui.themes.ValoTheme;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Logger;

/** @author cerimice **/
public final class AppointmentDlg extends TemplateDlg<Appointment>{
    
    public AppointmentDlg(){
        searchField.setPlaceholder(language.getProperty("appointmentDlg.searchField"));
        grid.addComponentColumn(this::buildButtonResendEmail).setCaption("").setMaximumWidth(50);
        grid.addComponentColumn(this::buildButtonResendSms).setCaption("").setMaximumWidth(50);
        grid.addComponentColumn(this::buildButtonChangeActiveAppointment).setCaption(language.getProperty("appointmentDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addColumn(Appointment::getCode).setCaption(language.getProperty("appointmentDlg.gridColumnCode"));
        grid.addColumn(this::creationDate2Date,new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("appointmentDlg.gridColumnCreationDate"));
        grid.addColumn(this::appointmentDate2Date,new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("appointmentDlg.gridColumnAppointmentDate"));
        grid.addColumn(Appointment::getVisitorName).setCaption(language.getProperty("appointmentDlg.gridColumnVisitorName"));
        grid.addColumn(Appointment::getSubject).setCaption(language.getProperty("appointmentDlg.gridColumnSubject"));
        setCaption(language.getProperty("appointmentDlg.caption"));
        updateDlg();
    }
    
    private Date creationDate2Date(Appointment obj){
        return obj.creationDate2Date(ui.getTimeZone());
    }
    
    private Date appointmentDate2Date(Appointment obj){
        return obj.appointmentDate2Date(ui.getTimeZone());
    }
    
    private Button buildButtonResendEmail(Appointment obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("appointmentDlg.resendEmail"));
            component.setIcon(VaadinIcons.ENVELOPES_O);
            component.setEnabled(obj.isActive());
            component.addClickListener(event -> {
                try{
                    if(ui.getControllerAppointment().sendAppointmentEmail(ui,obj)){
                        Element.makeNotification(language.getProperty("appointmentDlg.resendEmailMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                    }
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonResendSms(Appointment obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("appointmentDlg.resendSms"));
            component.setIcon(VaadinIcons.PAPERPLANE_O);
            component.setEnabled(obj.isActive());
            component.addClickListener(event -> {
                try{
                    if(ui.getControllerAppointment().sendAppointmentMessageSMS(ui,obj)){
                        Element.makeNotification(language.getProperty("appointmentDlg.resendSmsMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                    }
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonChangeActiveAppointment(Appointment obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("appointmentDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Appointment objAppointment = ui.getControllerAppointment().getRepository().findById(obj.getId()).get();
                        objAppointment.setActive(!obj.isActive());
                    ui.getControllerAppointment().save(objAppointment);
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    @Override
    protected void buttonSearchEvent(){
        try{
            grid.setItems(ui.getControllerAppointment().getRepository().getByHostAndVisitorNameLikeOrderByCreationDateDesc(ui.getHost().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanelHost().setMainContent(new AppointmentModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Appointment obj){
        try{
            ui.getFactoryView().getMainPanelHost().setMainContent(new AppointmentModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
