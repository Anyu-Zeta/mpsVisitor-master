package com.tiamex.visitorTracking.view.admin.credential;

import com.tiamex.visitorTracking.persistence.model.Credential;
import com.tiamex.visitorTracking.report.base.pdf.CredentialReportPDF;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.StreamResource;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.text.ParseException;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CredentialDlg extends TemplateDlg<Credential>{
    
    public CredentialDlg(){
        
        searchField.setPlaceholder(language.getProperty("credentialDlg.searchField"));
        grid.addComponentColumn(this::buildButtonChangeActiveCredential).setCaption(language.getProperty("credentialDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addComponentColumn(this::buildButtonIsValidCredential).setCaption(language.getProperty("credentialDlg.gridColumnValid")).setMaximumWidth(100);
        grid.addComponentColumn(this::buildButtonCredentialReport).setMaximumWidth(100);
        grid.addComponentColumn(this::buildButtonSendCredentialReport).setMaximumWidth(100);
        grid.addColumn(Credential::getId).setCaption("");
        grid.addColumn(Credential::getName).setCaption(language.getProperty("credentialDlg.gridColumnName"));
        grid.addColumn(Credential::getEmail).setCaption(language.getProperty("credentialDlg.gridColumnEmail"));
        grid.addColumn(credential -> {try{return Utils.getFormatDateTime().format(Utils.toDate(credential.getValidityStartDate(ui.getTimeZone())));}catch(ParseException ex){return null;}}).setCaption(language.getProperty("credentialDlg.gridColumnValidityStartDate"));
        grid.addColumn(credential -> {try{return Utils.getFormatDateTime().format(Utils.toDate(credential.getValidityEndDate(ui.getTimeZone())));}catch(ParseException ex){return null;}}).setCaption(language.getProperty("credentialDlg.gridColumnValidityEndDate"));
        setCaption(language.getProperty("credentialDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonIsValidCredential(Credential obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("credentialDlg.gridColumnValid"));
            if(obj.isValid()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
        return component;
    }
    
    private Button buildButtonChangeActiveCredential(Credential obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("credentialDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Credential objCredential = ui.getControllerCredential().getRepository().findById(obj.getId()).get();
                        objCredential.setActive(!obj.isActive());
                    ui.getControllerCredential().save(objCredential);
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonCredentialReport(Credential obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("credentialDlg.gridColumnShowCredential"));
            component.setIcon(VaadinIcons.FILE_PICTURE);
            component.addClickListener(event -> {
                try{
                    ui.getPage().open(new StreamResource(new CredentialReportPDF(ui.getCompany(),language,obj),(Utils.getFormatIdLong()+".pdf").replace(" ", "")),"'-_-'",false);
                    //ui.addWindow(new ShowPDFDlg(new StreamResource(new CredentialReportPDF(ui.getCompany(),language,obj),(Utils.getFormatIdLong()+".pdf").replace(" ", ""))));
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonSendCredentialReport(Credential obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("credentialDlg.gridColumnSendCredential"));
            component.setIcon(VaadinIcons.PAPERPLANE_O);
            component.addClickListener(event -> {
                try{
                    ui.getControllerCredential().sendCredential(obj,ui.getTimeZone());
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
                }
            });
        return component;
    }
    
    @Override
    protected void buttonSearchEvent(){
        try{
            grid.setItems(ui.getControllerCredential().getRepository().getByHostAndNameLikeOrderByName(ui.getHost().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanelHost().setMainContent(new CredentialModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Credential obj){
        try{
            ui.getFactoryView().getMainPanelHost().setMainContent(new CredentialModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
