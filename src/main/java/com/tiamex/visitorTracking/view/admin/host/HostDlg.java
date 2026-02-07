package com.tiamex.visitorTracking.view.admin.host;

import com.tiamex.visitorTracking.persistence.model.Host;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.Notification;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
public final class HostDlg extends TemplateDlg<Host>{
    
    public HostDlg(){
        
        searchField.setPlaceholder(language.getProperty("hostDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveHost).setCaption(language.getProperty("hostDlg.gridColumnStatus")).setMaximumWidth(100);
        if((ui.getUser().getObjUserGroup().isRootUser()) || (ui.getUser().getObjUserGroup().isAdministrator())) grid.addComponentColumn(this::buildButtonRestorePassword).setCaption("").setMaximumWidth(100);
        grid.addColumn(Host::getName).setCaption(language.getProperty("hostDlg.gridColumnName"));
        grid.addColumn(Host::getEmail).setCaption(language.getProperty("hostDlg.gridColumnEmail"));
        grid.addColumn(Host::getCellPhone).setCaption(language.getProperty("hostDlg.gridColumnCellPhone"));
        grid.addColumn(Host::getObjLocation).setCaption(language.getProperty("hostDlg.gridColumnLocation"));
        setCaption(language.getProperty("hostDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveHost(Host obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("hostDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    ui.getControllerHost().setActive(obj,!obj.isActive());
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonRestorePassword(Host obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setIcon(VaadinIcons.REFRESH);
            component.setDescription(language.getProperty("hostDlg.gridColumnRestorePassword"));
            component.addClickListener(event -> {
                try{
                    if(ui.getControllerHost().restorePassword(obj)){
                        Element.makeNotification(language.getProperty("hostDlg.restorePasswordMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                    }
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }

    @Override
    protected void buttonSearchEvent(){
        try{
            grid.setItems(ui.getControllerHost().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new HostModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Host obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new HostModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
