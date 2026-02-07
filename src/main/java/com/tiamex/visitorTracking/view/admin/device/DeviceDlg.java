package com.tiamex.visitorTracking.view.admin.device;

import com.tiamex.visitorTracking.persistence.model.Device;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
public final class DeviceDlg extends TemplateDlg<Device>{
    
    public DeviceDlg(){
        
        searchField.setPlaceholder(language.getProperty("deviceDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveDevice).setCaption(language.getProperty("deviceDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addColumn(Device::getId).setCaption("");
        grid.addColumn(Device::getName).setCaption(language.getProperty("deviceDlg.gridColumnName"));
        grid.addColumn(Device::getLocation).setCaption(language.getProperty("deviceDlg.gridColumnLocation"));
        grid.addColumn(Device::getDeviceId).setCaption(language.getProperty("deviceDlg.gridColumnDeviceId"));
        grid.addColumn(Device::getManufacturer).setCaption(language.getProperty("deviceDlg.gridColumnManufacturer"));
        grid.addColumn(Device::getModel).setCaption(language.getProperty("deviceDlg.gridColumnModel"));
        setCaption(language.getProperty("deviceDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveDevice(Device obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("deviceDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Device objDevice = ui.getControllerDevice().getRepository().findById(obj.getId()).get();
                        objDevice.setActive(!obj.isActive());
                    ui.getControllerDevice().save(objDevice);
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
            grid.setItems(ui.getControllerDevice().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new DeviceModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Device obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new DeviceModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
