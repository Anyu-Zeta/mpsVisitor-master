package com.tiamex.visitorTracking.view.admin.badge;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Badge;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;

/** @author cerimice **/
public final class BadgeModalDlg extends TemplateModalDlg{
    
    private boolean activeFields;
    
    private CheckBox active;
    private CheckBox available;
    private TextField name;
    
    public BadgeModalDlg(){
        activeFields = false;
        this.initDlg();
    }
    
    public BadgeModalDlg(long id){
        activeFields = true;
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        active = new CheckBox();
            active.setValue(true);
        available = new CheckBox();
            available.setValue(false);
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("badgeModalDlg.textfieldName"));
            name.setRequiredIndicatorVisible(true);
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
        
        try{
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("badgeModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            Badge obj = ui.getControllerBadge().getRepository().findById(id).get();
                this.id = obj.getId();
                active.setValue(obj.isActive());
                available.setValue(obj.isAvailable());
                name.setValue(obj.getName());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Badge obj = new Badge();
                obj.setId(id);
                obj.setCompany(ui.getCompany().getId());
                obj.setActive(active.getValue());
                obj.setAvailable(available.getValue());
                obj.setName(name.getValue());
            obj = ui.getControllerBadge().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("badgeModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getBadgeDlg());
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getBadgeDlg());
    }
}
