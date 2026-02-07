package com.tiamex.visitorTracking.view.accessLog;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.persistence.model.AccessLogAttachment;
import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.persistence.model.Device;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.DateTimeField;
import com.vaadin.ui.Grid;
import com.vaadin.ui.TabSheet;
import com.vaadin.ui.TextField;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
public final class AccessLogInformationWin extends TemplateModalWin{
    
    private TextField visitorName;
    private TextField hostName;
    private TextField hostLocation;
    private TextField subject;
    private DateTimeField checkIn;
    private DateTimeField checkOut;
    private ComboBox<Badge> badge;
    private ComboBox<Device> device;
    private TextField customField01;
    private TextField customField02;
    private TextField customField03;
    private TextField customField04;
    private TextField customField05;
    private TextField customField06;
    private TextField customField07;
    private TextField customField08;
    private TextField customField09;
    private TextField customField10;
    
    private Grid<AccessLogAttachment> attachments;
    
    public AccessLogInformationWin(long id){
        initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        delete.setVisible(false);
        accept.setVisible(false);
        cancel.setCaption(language.getProperty("accessLogInformationWin.buttonCancel"));
        
        ResponsiveLayout contentTab1 = new ResponsiveLayout();
            Element.cfgLayoutComponent(contentTab1);
        
        visitorName = new TextField();
            Element.cfgComponent(visitorName,language.getProperty("accessLogInformationWin.textfieldVisitorName"));
            visitorName.setEnabled(false);
        hostName = new TextField();
            Element.cfgComponent(hostName,language.getProperty("accessLogInformationWin.textfieldHostName"));
            hostName.setEnabled(false);
        hostLocation = new TextField();
            Element.cfgComponent(hostLocation,language.getProperty("accessLogInformationWin.textfieldHostLocation"));
            hostLocation.setEnabled(false);
        subject = new TextField();
            Element.cfgComponent(subject,language.getProperty("accessLogInformationWin.textfieldSubject"));
            subject.setEnabled(false);
        checkIn = new DateTimeField();
            Element.cfgComponent(checkIn,language.getProperty("accessLogInformationWin.datefieldCheckIn"));
            checkIn.setEnabled(false);
        checkOut = new DateTimeField();
            Element.cfgComponent(checkOut,language.getProperty("accessLogInformationWin.datefieldCheckOut"));
            checkOut.setEnabled(false);
        badge = new ComboBox<>();
            Element.cfgComponent(badge,language.getProperty("accessLogInformationWin.datefieldBadge"));
            badge.setEnabled(false);
        device = new ComboBox<>();
            Element.cfgComponent(device,language.getProperty("accessLogInformationWin.datefieldDevice"));
            device.setEnabled(false);
        ResponsiveRow fieldsRow = contentTab1.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(fieldsRow,true,false);
            fieldsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(visitorName);
            fieldsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(hostName);
            fieldsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(hostLocation);
            fieldsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(subject);
            fieldsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(checkIn);
            fieldsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(checkOut);
            fieldsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(device);
        
        /** Customfields**/
        customField01 = new TextField();
            customField01.setEnabled(false);
        customField02 = new TextField();
            customField02.setEnabled(false);
        customField03 = new TextField();
            customField03.setEnabled(false);
        customField04 = new TextField();
            customField04.setEnabled(false);
        customField05 = new TextField();
            customField05.setEnabled(false);
        customField06 = new TextField();
            customField06.setEnabled(false);
        customField07 = new TextField();
            customField07.setEnabled(false);
        customField08 = new TextField();
            customField08.setEnabled(false);
        customField09 = new TextField();
            customField09.setEnabled(false);
        customField10 = new TextField();
            customField10.setEnabled(false);
        CompanyCustomfield companyCustomfield = ui.getCompany().getListCompanyCustomfieldAccessLogs().get(0);
        ResponsiveRow customFieldsRows = contentTab1.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(customFieldsRows,true,false);
            if(companyCustomfield.isActiveUseBadges()){customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(badge);}
            if(companyCustomfield.isActiveCustomfield01()){Element.cfgComponent(customField01,companyCustomfield.getNameCustomfield01()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField01);}
            if(companyCustomfield.isActiveCustomfield02()){Element.cfgComponent(customField02,companyCustomfield.getNameCustomfield02()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField02);}
            if(companyCustomfield.isActiveCustomfield03()){Element.cfgComponent(customField03,companyCustomfield.getNameCustomfield03()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField03);}
            if(companyCustomfield.isActiveCustomfield04()){Element.cfgComponent(customField04,companyCustomfield.getNameCustomfield04()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField04);}
            if(companyCustomfield.isActiveCustomfield05()){Element.cfgComponent(customField05,companyCustomfield.getNameCustomfield05()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField05);}
            if(companyCustomfield.isActiveCustomfield06()){Element.cfgComponent(customField06,companyCustomfield.getNameCustomfield06()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField06);}
            if(companyCustomfield.isActiveCustomfield07()){Element.cfgComponent(customField07,companyCustomfield.getNameCustomfield07()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField07);}
            if(companyCustomfield.isActiveCustomfield08()){Element.cfgComponent(customField08,companyCustomfield.getNameCustomfield08()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField08);}
            if(companyCustomfield.isActiveCustomfield09()){Element.cfgComponent(customField09,companyCustomfield.getNameCustomfield09()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField09);}
            if(companyCustomfield.isActiveCustomfield10()){Element.cfgComponent(customField10,companyCustomfield.getNameCustomfield10()); customFieldsRows.addColumn().withDisplayRules(12,12,12,12).withComponent(customField10);}
        
        attachments = new Grid<>();
            Element.cfgComponent(attachments,"<b><center>"+language.getProperty("accessLogInformationWin.gridAttachments")+"</center></b>");
            attachments.addColumn(AccessLogAttachment::getDate).setCaption(language.getProperty("accessLogInformationWin.gridAttachmentsColumnDate"));
            attachments.addColumn(AccessLogAttachment::getDescription).setCaption(language.getProperty("accessLogInformationWin.gridAttachmentsColumnDescription"));
            attachments.addComponentColumn(this::buildButtonViewInfo).setMaximumWidth(100);
        ResponsiveLayout contentTab2 = new ResponsiveLayout();
            Element.cfgLayoutComponent(contentTab2);
            ResponsiveRow attachmentsRow = contentTab2.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(attachmentsRow,true,false);
                attachmentsRow.addColumn().withDisplayRules(12,12,12,12).withComponent(attachments);
        
        try{
            device.setItems(ui.getControllerDevice().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),""));
            badge.setItems(ui.getControllerBadge().getRepository().getByCompanyAndNameLike(ui.getCompany().getId(),""));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        TabSheet content = new TabSheet();
            Element.cfgComponent(content);
            content.addTab(contentTab1,language.getProperty("accessLogInformationWin.tab1Caption"));
            content.addTab(contentTab2,language.getProperty("accessLogInformationWin.tab2Caption"));
        
        contentLayout.addComponent(content);
        setHeight("70%");
        setWidth("50%");
    }

    @Override
    protected void loadData(long id){
        try{
            AccessLog obj = ui.getControllerAccessLog().getRepository().getOne(id);
            visitorName.setValue(obj.getVisitorName());
            hostName.setValue(obj.getHostName());
            hostLocation.setValue(obj.getHostLocation());
            subject.setValue(obj.getSubject());
            checkIn.setValue(obj.getCheckIn(ui.getTimeZone()));
            checkOut.setValue(obj.getCheckOut(ui.getTimeZone()));
            badge.setValue(obj.getObjBadge());
            device.setValue(obj.getObjDevice());
            customField01.setValue(obj.getCustomField01());
            customField02.setValue(obj.getCustomField02());
            customField03.setValue(obj.getCustomField03());
            customField04.setValue(obj.getCustomField04());
            customField05.setValue(obj.getCustomField05());
            customField06.setValue(obj.getCustomField06());
            customField07.setValue(obj.getCustomField07());
            customField08.setValue(obj.getCustomField08());
            customField09.setValue(obj.getCustomField09());
            customField10.setValue(obj.getCustomField10());
            attachments.setItems(obj.getListAccessLogAttachments());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    private Button buildButtonViewInfo(AccessLogAttachment obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setIcon(VaadinIcons.EYE);
            component.addClickListener(event -> {
                try{
                    ui.addWindow(new AccessLogAttachmentViewDlg(obj.getId()));
                }catch(IllegalArgumentException | NullPointerException ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }

    @Override protected void buttonDeleteEvent(){}
    @Override protected void buttonAcceptEvent(){}
    @Override protected void buttonCancelEvent(){close();}
}
