package com.tiamex.visitorTracking.view.admin.user;

import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.Notification;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Level;
import java.util.logging.Logger;

/** @author cerimice **/
public final class UserDlg extends TemplateDlg<User>{

    public UserDlg(){
        searchField.setPlaceholder(language.getProperty("userDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveUser).setCaption(language.getProperty("userDlg.gridColumnStatus")).setMaximumWidth(100);
        if(ui.getUser().getObjUserGroup().isRootUser() || ui.getUser().getObjUserGroup().isAdministrator()) grid.addComponentColumn(this::buildButtonRestorePassword).setCaption("").setMaximumWidth(100);
        grid.addColumn(User::getName).setCaption(language.getProperty("userDlg.gridColumnName"));
        grid.addColumn(User::getNickname).setCaption(language.getProperty("userDlg.gridColumnNickname"));
        grid.addColumn(User::getEmail).setCaption(language.getProperty("userDlg.gridColumnEmail"));
        grid.addColumn(User::getCellPhone).setCaption(language.getProperty("userDlg.gridColumnCellPhone"));
        grid.addColumn(User::getObjUserGroup).setCaption(language.getProperty("userDlg.gridColumnGroup"));
        setCaption(language.getProperty("userDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveUser(User obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("userDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    ui.getControllerUser().setActive(obj,!obj.isActive());
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonRestorePassword(User obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setIcon(VaadinIcons.REFRESH);
            component.setDescription(language.getProperty("userDlg.gridColumnRestorePassword"));
            component.addClickListener(event -> {
                try{
                    if(ui.getControllerUser().restorePassword(obj)){
                        Element.makeNotification(language.getProperty("userDlg.restorePasswordMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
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
            grid.setItems(ui.getControllerUser().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new UserModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override
    protected void eventEditButtonGrid(User obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new UserModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
