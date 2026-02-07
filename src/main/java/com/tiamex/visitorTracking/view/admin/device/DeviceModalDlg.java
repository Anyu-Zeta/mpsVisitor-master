package com.tiamex.visitorTracking.view.admin.device;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Device;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;

/** @author cerimice **/
public final class DeviceModalDlg extends TemplateModalDlg{
    
    private boolean activeFields;
    
    private CheckBox active;
    private CheckBox assigned;
    private TextField name;
    private TextField location;
    private TextField deviceId;
    private TextField manufacturer;
    private TextField model;
    private TextField deviceCode;
    
    
    public DeviceModalDlg(){
        activeFields = false;
        this.initDlg();
    }
    
    public DeviceModalDlg(long id){
        activeFields = true;
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        active = new CheckBox();
            active.setValue(true);
        assigned = new CheckBox();
            assigned.setValue(false);
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("deviceModalDlg.textfieldName"));
            name.setRequiredIndicatorVisible(true);
        location = new TextField();
            Element.cfgComponent(location,language.getProperty("deviceModalDlg.comboboxLocation"));
            location.setRequiredIndicatorVisible(true);
        deviceId = new TextField();
            Element.cfgComponent(deviceId,language.getProperty("deviceModalDlg.textfieldDeviceId"));
        manufacturer = new TextField();
            Element.cfgComponent(manufacturer,language.getProperty("deviceModalDlg.textfieldManufacturer"));
        model = new TextField();
            Element.cfgComponent(model,language.getProperty("deviceModalDlg.textfieldModel"));
        deviceCode = new TextField();
            Element.cfgComponent(deviceCode,language.getProperty("deviceModalDlg.textfieldDeviceCode"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(location);
            if(activeFields){
                row1.addColumn().withDisplayRules(12,12,12,12).withComponent(deviceId);
                row1.addColumn().withDisplayRules(12,12,12,12).withComponent(manufacturer);
                row1.addColumn().withDisplayRules(12,12,12,12).withComponent(model);
                row1.addColumn().withDisplayRules(12,12,12,12).withComponent(deviceCode);
            }
            
        
        try{
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("deviceModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            Device obj = ui.getControllerDevice().getRepository().findById(id).get();
                this.id = obj.getId();
                active.setValue(obj.isActive());
                assigned.setValue(obj.isAssigned());
                name.setValue(obj.getName());
                location.setValue(obj.getLocation());
                deviceId.setValue(obj.getDeviceId());
                manufacturer.setValue(obj.getManufacturer());
                model.setValue(obj.getModel());
                deviceCode.setValue(obj.getDeviceCode());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Device obj = new Device();
                obj.setId(id);
                obj.setCompany(ui.getCompany().getId());
                obj.setActive(active.getValue());
                obj.setAssigned(assigned.getValue());
                obj.setName(name.getValue());
                obj.setLocation(location.getValue());
                obj.setDeviceId(deviceId.getValue());
                obj.setManufacturer(manufacturer.getValue());
                obj.setModel(model.getValue());
                obj.setDeviceCode(deviceCode.getValue());
            obj = ui.getControllerDevice().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("deviceModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getDeviceDlg());
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getDeviceDlg());
    }
}
