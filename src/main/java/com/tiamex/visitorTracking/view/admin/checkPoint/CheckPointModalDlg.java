package com.tiamex.visitorTracking.view.admin.checkPoint;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.CheckPoint;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextArea;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;

/** @author cerimice **/
/** @company tiamex **/

public final class CheckPointModalDlg extends TemplateModalDlg{
    
    private TextField name;
    private TextArea description;    
    private CheckBox active;
    
    public CheckPointModalDlg(){
        this.initDlg();
    }
    
    public CheckPointModalDlg(long id){
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("checkPointModalDlg.textfieldName"));
            name.setRequiredIndicatorVisible(true);
        description = new TextArea();
            Element.cfgComponent(description,language.getProperty("checkPointModalDlg.textareaDescription"));
            description.setMaxLength(254);
        active = new CheckBox();
            active.setValue(true);
            Element.cfgComponent(active,language.getProperty("checkPointModalDlg.checkboxActive"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(description);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(active);
        
        try{
            //** Load data to combos
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("checkPointModalDlg.caption"));
        this.setCaptionAsHtml(true);
    }

    @Override
    protected void loadData(long id){
        try{
            CheckPoint obj = ui.getControllerCheckPoint().getRepository().findById(id).get();
                this.id = obj.getId();
                name.setValue(obj.getName());
                description.setValue(obj.getDescription());
                active.setValue(obj.isActive());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            CheckPoint obj = new CheckPoint();
            if(this.id >= 0){obj.setId(id);}
            obj.setName(name.getValue());
            obj.setCompany(ui.getCompany().getId());
            obj.setDescription(description.getValue());
            obj.setActive(active.getValue());
            obj = ui.getControllerCheckPoint().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("checkPointModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCheckPointDlg());
            }
        }catch(Exception ex){
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCheckPointDlg());
    }
}
