package com.tiamex.visitorTracking.view.main.admin;

import com.tiamex.visitorTracking.view.main.ShowLegalDlg;
import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.persistence.model.UserAccessLog;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.admin.user.UserChangePasswordDlg;
import com.tiamex.visitorTracking.view.admin.user.ShowEulaDlg;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.vaadin.event.ShortcutAction;
import com.vaadin.event.ShortcutListener;
import com.vaadin.server.ThemeResource;
import com.vaadin.shared.Position;
import com.vaadin.shared.ui.ContentMode;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Image;
import com.vaadin.ui.Label;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Panel;
import com.vaadin.ui.PasswordField;
import com.vaadin.ui.TextField;
import com.vaadin.ui.UI;
import com.vaadin.ui.themes.ValoTheme;
import java.util.Properties;
import java.util.logging.Logger;
import javax.servlet.http.Cookie;

/** @author cerimice **/
/** @company tiamex **/

public class LoginDlg extends Panel{
    
    private VisitorTrackingUI ui;
    private Properties language;
    private long attempt;
    
    private TextField user;
    private PasswordField password;
    private Button login;
    
    public LoginDlg(){
        initDlg();
        loadLastUser();
    }
    
    public LoginDlg(String user,String password){
        initDlg();
        this.user.setValue(user);
        this.password.setValue(password);
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguage();
        attempt = 0;
        
        ResponsiveLayout main = new ResponsiveLayout();
            Element.cfgLayoutComponent(main);
            main.setHeight("100%");
        
        Image logo = new Image("",new ThemeResource("images/logo/mainLogo.png"));
            Element.cfgComponent(logo);
        ResponsiveRow row = main.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(row,true,false);
            row.addColumn().withDisplayRules(12,9,4,3).withComponent(logo);
        
        user = new TextField();
            Element.cfgComponent(user,language.getProperty("loginDlg.textfieldUsuario"));
        ResponsiveRow row2 = main.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(row2,true,false);
            row2.addColumn().withDisplayRules(12,9,4,3).withComponent(user);
        
        password = new PasswordField();
            Element.cfgComponent(password,language.getProperty("loginDlg.paswordfieldPassword"));
            password.addShortcutListener(new ShortcutListener("Shortcut Name", ShortcutAction.KeyCode.ENTER, null){@Override public void handleAction(Object sender, Object target){buttonLoginEvent();}});
        ResponsiveRow row3 = main.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(row3,true,false);
            row3.addColumn().withDisplayRules(12,9,4,3).withComponent(password);
        
        login = new Button(language.getProperty("loginDlg.buttonAccept"));
            Element.cfgComponent(login);
            login.setWidth("100%");
            login.addClickListener((Button.ClickEvent event) -> {buttonLoginEvent();});
            login.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            login.addStyleName(ExtrasCSS.CARD_1);
        ResponsiveRow row4 = main.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(row4,true,false);
            row4.addColumn().withDisplayRules(12,9,4,3).withComponent(login);
        
        Label labelCopyright = new Label("<center>"+language.getProperty("loginDlg.labelCopyright")+"</center>");
            Element.cfgComponent(labelCopyright);
        Button buttonPrivacyPolic = new Button(language.getProperty("loginDlg.buttonPrivacyPolic"));
            Element.cfgComponent(buttonPrivacyPolic);
            buttonPrivacyPolic.addStyleName(ValoTheme.BUTTON_BORDERLESS);
            buttonPrivacyPolic.addClickListener(event -> {ui.addWindow(new ShowLegalDlg("privacyPolicy.leg",ui.getLanguage()));});
        ResponsiveRow row5 = main.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(row5,true,false);
            row5.addColumn().withDisplayRules(12,12,12,12).withComponent(labelCopyright);
            row5.addColumn().withDisplayRules(12,12,12,4).withComponent(buttonPrivacyPolic);
        
        this.setContent(main);
        this.setSizeFull();
    }
    
    private void obtainData(){
        try{
            UserAccessLog objUserAccessLog = new UserAccessLog();
                objUserAccessLog.setDate(Utils.getDateUniversal());
                objUserAccessLog.setUser(ui.getUser().getId());
                objUserAccessLog.setIp(UI.getCurrent().getPage().getWebBrowser().getAddress());
                objUserAccessLog.setBrowserApplication(UI.getCurrent().getPage().getWebBrowser().getBrowserApplication());
                objUserAccessLog.setBrowserVersion(UI.getCurrent().getPage().getWebBrowser().getBrowserVersion());
                objUserAccessLog.setTimeZoneId(UI.getCurrent().getPage().getWebBrowser().getTimeZoneId());
            ui.getControllerUserAccessLog().save(objUserAccessLog);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
        }
    }
    
    private void loadLastUser(){
        Cookie userCookie = ui.getCookie("userNameCookie");
        if(userCookie != null){
            user.setValue(userCookie.getValue());
        }
    }
    
    private void buttonLoginEvent(){
        try{
            User objUser = ui.getControllerUser().login(user.getValue(),password.getValue());
            if(objUser != null){
                ui.setTimeZone(UI.getCurrent().getPage().getWebBrowser().getTimeZoneId());
                ui.setUser(objUser);
                ui.setCompany(objUser.getObjCompany());
                ui.getLanguageUser().load(getClass().getResource("/language/"+objUser.getObjLanguage().getInitials()+".properties").openStream());
                
                if(!objUser.isActive()){
                    Element.makeNotification(language.getProperty("loginDlg.inactiveUserMessage"), Notification.Type.ASSISTIVE_NOTIFICATION, Position.TOP_CENTER).show(this.getUI().getPage());
                    return;
                }
                
                if(!ui.getCompany().getStatusCompany() && !objUser.getObjUserGroup().isRootUser()){
                    Element.makeNotification(language.getProperty("loginDlg.inactiveCompany"), Notification.Type.ASSISTIVE_NOTIFICATION, Position.TOP_CENTER).show(this.getUI().getPage());
                    return;
                }
                
                obtainData();
                ui.setContent(ui.getFactoryView().getMainPanel());
                ui.createCookie("userNameCookie",user.getValue());
                Cookie userCookie = ui.getCookie("userNameCookie");
                if(!objUser.isAcceptEULA()){ui.addWindow(new ShowEulaDlg(true));}
                if(objUser.isChangePassword()){ui.setContent(new UserChangePasswordDlg());}
            }
        }catch(Exception ex){
            attempt++;
            if(attempt >= 3){
                ui.getControllerUser().inactivate(user.getValue());
                setContent(new InactivateAccountMessage());
            }
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE,Position.TOP_CENTER).show(ui.getPage());
        }
    }
}

class InactivateAccountMessage extends Panel{
    private VisitorTrackingUI ui;
    private Properties language;
    
    public InactivateAccountMessage(){
        initDlg();
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguage();
        
        ResponsiveLayout main = new ResponsiveLayout();
            Element.cfgLayoutComponent(main);
            main.setSizeFull();
            
        Image logo = new Image("",new ThemeResource("images/logo/mainLogo.png"));
            Element.cfgComponent(logo);
        Label label1 = new Label(language.getProperty("loginDlg.inactiveUserMessage"),ContentMode.HTML);
            Element.cfgComponent(label1);
        ResponsiveRow row = main.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(row,true,false);
            row.addColumn().withDisplayRules(12,6,6,4).withComponent(logo);
            row.addColumn().withDisplayRules(12,12,12,12).withComponent(label1);
        
        setContent(main);
        setSizeFull();
    }
}
