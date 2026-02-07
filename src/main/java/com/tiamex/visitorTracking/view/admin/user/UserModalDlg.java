package com.tiamex.visitorTracking.view.admin.user;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Language;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.persistence.model.UserGroup;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.shared.Position;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Panel;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter.Options;

/** @author cerimice **/
/** @company tiamex **/

public final class UserModalDlg extends TemplateModalDlg{
    private TextField name;
    private TextField nickname;
    private TextField cellPhone;
    private TextField email;
    private ComboBox<UserGroup> userGroup;
    private ComboBox<Language> languages;
    private CheckBox active;
    private CheckBox acceptEULA;
    
    public UserModalDlg(){
        initDlg();
    }
    
    public UserModalDlg(long id){
        initDlg();
        loadData(id);
        userGroup.setEnabled(!ui.getUser().getObjUserGroup().isUser());
    }
    
    private void initDlg(){
        Options options = new Options();
            options.setBlocks(3,3,4);
            options.setDelimiters("-","-");
            options.setNumericOnly(true);
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("userModalDlg.textfieldName"));
            name.setRequiredIndicatorVisible(true);
        nickname = new TextField();
            Element.cfgComponent(nickname,language.getProperty("userModalDlg.textfieldNickname"));
            nickname.setRequiredIndicatorVisible(true);
        cellPhone = new TextField();
            Element.cfgComponent(cellPhone,language.getProperty("userModalDlg.textfieldCellPhone"));
            new CustomStringBlockFormatter(options).extend(cellPhone);
        email = new TextField();
            Element.cfgComponent(email,language.getProperty("userModalDlg.textfieldEmail"));
            email.setRequiredIndicatorVisible(true);
        languages = new ComboBox<>();
            Element.cfgComponent(languages,language.getProperty("userModalDlg.comboboxLanguages"));
            languages.setRequiredIndicatorVisible(true);
        userGroup = new ComboBox<>();
            Element.cfgComponent(userGroup,language.getProperty("userModalDlg.comboboxUsergroup"));
            userGroup.setRequiredIndicatorVisible(true);
        active = new CheckBox();
            active.setValue(true);
        acceptEULA = new CheckBox();
            acceptEULA.setValue(false);
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(nickname);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(cellPhone);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(email);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(languages);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(userGroup);
        
        try{
            userGroup.setItems(ui.getControllerUserGroup().getByUser(ui.getUser()));
            languages.setItems(ui.getControllerLanguage().getRepository().findAll());
            languages.setValue(ui.getCompany().getObjLanguages());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("userModalDlg.caption"));
    }

    @Override
    protected void loadData(long id){
        try{
            User obj = ui.getControllerUser().getRepository().findById(id).get();
                this.id = obj.getId();
                cellPhone.setValue(obj.getCellPhone());
                email.setValue(obj.getEmail());
                languages.setValue(obj.getObjLanguage());
                name.setValue(obj.getName());
                nickname.setValue(obj.getNickname());
                userGroup.setValue(obj.getObjUserGroup());
                active.setValue(obj.isActive());
                acceptEULA.setValue(obj.isAcceptEULA());
            email.setEnabled(false);
        }catch(Exception ex){
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE,Position.TOP_CENTER).show(ui.getPage());
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            User obj = new User();
            obj.setId(id);
            obj.setCellPhone(cellPhone.getValue());
            obj.setEmail(email.getValue());
            obj.setLanguage(languages.getValue()==null?0:languages.getValue().getId());
            obj.setName(name.getValue());
            obj.setNickname(nickname.getValue());
            obj.setUserGroup(userGroup.getValue()==null?0:userGroup.getValue().getId());
            obj.setActive(active.getValue());
            obj.setAcceptEULA(acceptEULA.getValue());
            obj.setCompany(ui.getCompany().getId());
            obj = ui.getControllerUser().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("userModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                if(ui.getUser().getObjUserGroup().isRootUser() || ui.getUser().getObjUserGroup().isAdministrator()){
                    ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getUserDlg());
                }else{
                    ui.getFactoryView().getMainPanel().setMainContent(new Panel());
                }
            }
        }catch(Exception ex){
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE,Position.TOP_CENTER).show(ui.getPage());
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonCancelEvent(){
        if(ui.getUser().getObjUserGroup().isRootUser() || ui.getUser().getObjUserGroup().isAdministrator()){
            ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getUserDlg());
        }else{
            ui.getFactoryView().getMainPanel().setMainContent(new Panel());
        }
    }
}
