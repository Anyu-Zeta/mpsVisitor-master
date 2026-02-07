package com.tiamex.visitorTracking.view.admin.credential;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Credential;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.DateTimeField;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextField;
import java.time.LocalDateTime;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CredentialModalDlg extends TemplateModalDlg{
    
    private TextField name;
    private TextField email;
    private TextField telephone;
    private DateTimeField validityStartDate;
    private DateTimeField validityEndDate;
    private CheckBox active;
    
    public CredentialModalDlg(){
        this.initDlg();
    }
    
    public CredentialModalDlg(long id){
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("credentialModalDlg.name"));
            name.setRequiredIndicatorVisible(true);
        email = new TextField();
            Element.cfgComponent(email,language.getProperty("credentialModalDlg.email"));
            email.setRequiredIndicatorVisible(true);
        telephone = new TextField();
            Element.cfgComponent(telephone,language.getProperty("credentialModalDlg.telephone"));
        validityStartDate = new DateTimeField();
            Element.cfgComponent(validityStartDate,language.getProperty("credentialModalDlg.validityStartDate"));
            validityStartDate.setValue(LocalDateTime.now());
        validityEndDate = new DateTimeField();
            Element.cfgComponent(validityEndDate,language.getProperty("credentialModalDlg.validityEndDate"));
            validityEndDate.setValue(LocalDateTime.now().plusDays(30));
        active = new CheckBox();
            Element.cfgComponent(active,language.getProperty("credentialModalDlg.active"));
            active.setValue(true);
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(email);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(telephone);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(validityStartDate);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(validityEndDate);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(active);
        
        try{
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("credentialModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            Credential obj = ui.getControllerCredential().getRepository().getOne(id);
                this.id = obj.getId();
                active.setValue(obj.isActive());
                name.setValue(obj.getName());
                email.setValue(obj.getEmail());
                telephone.setValue(obj.getTelephone());
                validityStartDate.setValue(obj.getValidityStartDate(ui.getTimeZone()));
                validityEndDate.setValue(obj.getValidityEndDate(ui.getTimeZone()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Credential obj = new Credential();
                obj.setId(id);
                obj.setHost(ui.getHost().getId());
                obj.setActive(active.getValue());
                obj.setName(name.getValue());
                obj.setEmail(email.getValue());
                obj.setTelephone(telephone.getValue());
                obj.setValidityStartDate(Utils.getLocalDateTimeUniversalZone(validityStartDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL));
                obj.setValidityEndDate(Utils.getLocalDateTimeUniversalZone(validityEndDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL));
                obj.setCreationDate(Utils.getUniversalTimeZone());
                obj.setModificationDate(Utils.getUniversalTimeZone());
    
            obj = ui.getControllerCredential().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("credentialModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanelHost().setMainContent(ui.getFactoryView().getCredentialDlg());
            }
            ui.getControllerCredential().sendCredential(obj,ui.getTimeZone()); //Sending credential through email
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        //ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCredentialDlg());
        ui.getFactoryView().getMainPanelHost().setMainContent(ui.getFactoryView().getCredentialDlg());
    }
}
