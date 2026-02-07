package com.tiamex.visitorTracking.view.admin.badge;

import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
public final class BadgeDlg extends TemplateDlg<Badge>{
    
    public BadgeDlg(){
        
        searchField.setPlaceholder(language.getProperty("badgeDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveBadge).setCaption(language.getProperty("badgeDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addComponentColumn(this::buildButtonChangeAvailableBadge).setCaption(language.getProperty("badgeDlg.gridColumnAvailable")).setMaximumWidth(100);
        grid.addColumn(Badge::getId).setCaption(language.getProperty("badgeDlg.gridColumnId"));
        grid.addColumn(Badge::getName).setCaption(language.getProperty("badgeDlg.gridColumnName"));
        
        setCaption(language.getProperty("badgeDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveBadge(Badge obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("badgeDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Badge objBadge = ui.getControllerBadge().getRepository().findById(obj.getId()).get();
                        objBadge.setActive(!obj.isActive());
                    ui.getControllerBadge().save(objBadge);
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonChangeAvailableBadge(Badge obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("badgeDlg.gridColumnAvailable"));
            if(obj.isAvailable()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Badge objBadge = ui.getControllerBadge().getRepository().findById(obj.getId()).get();
                        objBadge.setAvailable(!obj.isAvailable());
                    ui.getControllerBadge().save(objBadge);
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
            grid.setItems(ui.getControllerBadge().getRepository().getByCompanyAndNameLike(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new BadgeModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Badge obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new BadgeModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
