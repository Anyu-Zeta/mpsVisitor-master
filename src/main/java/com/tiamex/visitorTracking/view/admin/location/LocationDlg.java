package com.tiamex.visitorTracking.view.admin.location;

import com.tiamex.visitorTracking.persistence.model.Location;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Level;
import java.util.logging.Logger;

/** @author cerimice **/

public final class LocationDlg extends TemplateDlg<Location>{
    
    public LocationDlg(){
        
        searchField.setPlaceholder(language.getProperty("locationDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveLocation).setCaption(language.getProperty("locationDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addColumn(Location::getName).setCaption(language.getProperty("locationDlg.gridColumnName"));
        grid.addColumn(Location::getDescription).setCaption(language.getProperty("locationDlg.gridColumnDescription"));
        setCaption(language.getProperty("locationDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveLocation(Location obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("locationDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Location objLocation = ui.getControllerLocation().getRepository().findById(obj.getId()).get();
                        objLocation.setActive(!obj.isActive());
                    ui.getControllerLocation().save(objLocation);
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
            grid.setItems(ui.getControllerLocation().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new LocationModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Location obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new LocationModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}