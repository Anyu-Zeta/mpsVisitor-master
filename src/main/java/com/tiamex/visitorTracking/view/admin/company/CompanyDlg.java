package com.tiamex.visitorTracking.view.admin.company;

import com.tiamex.visitorTracking.mailer.MailerBase;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyMailing;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.renderers.DateRenderer;
import com.vaadin.ui.themes.ValoTheme;
import java.text.SimpleDateFormat;
import java.util.logging.Logger;

/** @author cerimice **/
public class CompanyDlg extends TemplateDlg<Company>{
    
    public CompanyDlg(){
        initDlg();
    }
    
    private void initDlg(){
        searchField.setPlaceholder(language.getProperty("companyDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonResendWelcomeEmail).setMaximumWidth(50);
        grid.addComponentColumn(this::buildButtonChangeActiveCompany).setMaximumWidth(75);
        grid.addComponentColumn(this::buildButtonViewsContracts).setCaption("").setMaximumWidth(50);
        grid.addComponentColumn(this::buildButtonViewsNotes).setCaption("").setMaximumWidth(50);
        grid.addColumn(Company::getId).setCaption(language.getProperty("companyDlg.gridColumnId"));
        grid.addColumn(Company::getCompanyName).setCaption(language.getProperty("companyDlg.gridColumnCompanyName"));
        grid.addColumn(Company::getContactFullName).setCaption(language.getProperty("companyDlg.gridColumnCompanyContactFullName"));
        grid.addColumn(Company::getContactEmail).setCaption(language.getProperty("companyDlg.gridColumnCompanyContactEmail"));
        grid.addColumn(Company::getContractType).setCaption(language.getProperty("companyDlg.gridColumnCompanyContractType"));
        grid.addColumn(Company::getContractLeftDays).setCaption(language.getProperty("companyDlg.gridColumnCompanyContractLeftDuration"));
        grid.addColumn(Company::getContractStartDate,new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("companyDlg.gridColumnCompanyContractStartDate"));
        grid.addColumn(Company::getContractEndDate,new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("companyDlg.gridColumnCompanyContractEndDate"));
        
        setCaption(language.getProperty("companyDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonResendWelcomeEmail(Company obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("companyDlg.gridButtonResendWelcomeEmail"));
            component.setIcon(VaadinIcons.OUTBOX);
            component.addClickListener(event -> {
                try{
                    Company objCompany = ui.getControllerCompany().getRepository().findById(obj.getId()).get();
                    CompanyMailing objCompanyMailing = objCompany.getListCompanyMailings().get(0);
                    MailerBase mailer = new MailerBase(objCompanyMailing,Element.getUI());
                    mailer.sendCompanyWelcome(objCompany);
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonChangeActiveCompany(Company obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("companyDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Company objCompany = ui.getControllerCompany().getRepository().findById(obj.getId()).get();
                        objCompany.setActive(!obj.isActive());
                    ui.getControllerCompany().save(objCompany);
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonViewsContracts(Company obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setIcon(VaadinIcons.FOLDER_OPEN);
            component.setDescription(language.getProperty("companyDlg.gridButtonViewsContractsTooltip"));
            component.addClickListener(event -> {
                try{
                    ui.addWindow(new CompanyContractWin(obj.getId()));
                }catch(IllegalArgumentException | NullPointerException ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonViewsNotes(Company obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setIcon(VaadinIcons.ENVELOPES);
            component.setDescription(language.getProperty("companyDlg.gridButtonViewsNotesTooltip"));
            component.addClickListener(event -> {
                try{
                    ui.addWindow(new CompanyNoteWin(obj.getId()));
                }catch(IllegalArgumentException | NullPointerException ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    @Override
    protected void buttonSearchEvent(){
        try{
            grid.setItems(ui.getControllerCompany().getRepository().getByCompanyNameLikeOrderByCompanyName(searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new CompanyModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Company obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new CompanyModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
