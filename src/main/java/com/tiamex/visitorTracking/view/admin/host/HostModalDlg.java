package com.tiamex.visitorTracking.view.admin.host;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Host;
import com.tiamex.visitorTracking.persistence.model.Language;
import com.tiamex.visitorTracking.persistence.model.Location;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Panel;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter;

/** @author cerimice **/
public final class HostModalDlg extends TemplateModalDlg{
    
    private TextField name;
    private ComboBox<Location> location;
    private TextField cellPhone;
    private TextField email;
    private ComboBox<Language> languages;
    private CheckBox active;
    private CheckBox acceptEULA;
    
    public HostModalDlg(){
        this.initDlg();
    }
    
    public HostModalDlg(long id){
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("hostModalDlg.textfieldName"));
            name.setRequiredIndicatorVisible(true);
        location = new ComboBox<>();
            Element.cfgComponent(location,language.getProperty("hostModalDlg.comboboxLocation"));
            location.setRequiredIndicatorVisible(true);
        email = new TextField();
            Element.cfgComponent(email,language.getProperty("hostModalDlg.textfieldEmail"));
            email.setRequiredIndicatorVisible(true);
        cellPhone = new TextField();
            Element.cfgComponent(cellPhone,language.getProperty("hostModalDlg.textfieldCellPhone"));
            CustomStringBlockFormatter.Options options = new CustomStringBlockFormatter.Options();
                options.setBlocks(3,3,4);
                options.setDelimiters("-","-");
                options.setNumericOnly(true);
            new CustomStringBlockFormatter(options).extend(cellPhone);
        languages = new ComboBox<>();
            Element.cfgComponent(languages,language.getProperty("hostModalDlg.comboboxLanguages"));
            languages.setRequiredIndicatorVisible(true);
            languages.setValue(ui.getCompany().getObjLanguages());
        active = new CheckBox();
            active.setValue(true);
        acceptEULA = new CheckBox();
            acceptEULA.setValue(false);
        
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(location);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(email);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(cellPhone);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(languages);
        
        try{
            location.setItems(ui.getControllerLocation().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),"%"));
            languages.setItems(ui.getControllerLanguage().getRepository().findAll());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("hostModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            Host obj = ui.getControllerHost().getRepository().findById(id).get();
            this.id = obj.getId();
            name.setValue(obj.getName());
            location.setValue(obj.getObjLocation());
            email.setValue(obj.getEmail());
            cellPhone.setValue(obj.getCellPhone());
            languages.setValue(obj.getObjLanguage());
            active.setValue(obj.isActive());
            acceptEULA.setValue(obj.isActive());
            
            email.setEnabled(
                ui.getUser().getObjUserGroup().isRootUser()
                || ui.getUser().getObjUserGroup().isAdministrator()
            );
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Host obj = new Host();
                obj.setId(id);
                obj.setAcceptEULA(acceptEULA.getValue());
                obj.setActive(active.getValue());
                obj.setCellPhone(cellPhone.getValue());
                obj.setCompany(ui.getCompany().getId());
                obj.setEmail(email.getValue());
                obj.setLanguage(languages.getValue()==null?0:languages.getValue().getId());
                obj.setLocation(location.getValue()==null?0:location.getValue().getId());
                obj.setName(name.getValue());
            obj = ui.getControllerHost().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("hostModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                if(ui.getUser() != null){
                    ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getHostDlg());
                }else{
                    if(ui.getHost()!= null){
                        ui.getFactoryView().getMainPanelHost().setMainContent(new Panel());
                    }
                }
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        if(ui.getUser() != null){
            ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getHostDlg());
        }else{
            Panel objPanel = new Panel();
                objPanel.setWidth("100%");
                objPanel.setHeight(Element.windowHeightPx(70) + "px");
            ui.getFactoryView().getMainPanelHost().setMainContent(objPanel);
        }
    }
}
