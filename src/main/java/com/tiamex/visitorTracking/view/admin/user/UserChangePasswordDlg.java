package com.tiamex.visitorTracking.view.admin.user;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.shared.Position;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Label;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Panel;
import com.vaadin.ui.PasswordField;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
/** @company tiamex **/

public class UserChangePasswordDlg extends TemplateModalDlg{
    
    private PasswordField passwordOld;
    private PasswordField passwordNew1;
    private PasswordField passwordNew2;
    
    public UserChangePasswordDlg(){
        initDlg();
    }
    
    private void initDlg(){
        ResponsiveLayout content = new ResponsiveLayout();
        
        Label label1 = new Label(language.getProperty("userChangePasswordDlg.label1"));
            Element.cfgComponent(label1);
            label1.addStyleName(ValoTheme.LABEL_H2);
        passwordOld = new PasswordField();
            Element.cfgComponent(passwordOld,language.getProperty("userChangePasswordDlg.passwordOld"));
        Label label2 = new Label(language.getProperty("userChangePasswordDlg.label2"));
            Element.cfgComponent(label2);
            label2.addStyleName(ValoTheme.LABEL_H3);
        passwordNew1 = new PasswordField();
            Element.cfgComponent(passwordNew1,language.getProperty("userChangePasswordDlg.passwordNew1"));
        passwordNew2 = new PasswordField();
            Element.cfgComponent(passwordNew2,language.getProperty("userChangePasswordDlg.passwordNew2"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,10,10,10).withComponent(label1);
            row1.addColumn().withDisplayRules(12,10,10,10).withComponent(passwordOld);
            row1.addColumn().withDisplayRules(12,10,10,10).withComponent(label2);
            row1.addColumn().withDisplayRules(12,10,10,10).withComponent(passwordNew1);
            row1.addColumn().withDisplayRules(12,10,10,10).withComponent(passwordNew2);
        
        this.contentLayout.addComponent(content);
        this.setCaption("<center><b>"+language.getProperty("userChangePasswordDlg.caption")+"</b></center>");
        passwordOld.focus();
        
    }
    
    @Override
    protected void loadData(long id){
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            User user = ui.getUser();
            if(ui.getControllerUser().changePassword(user,passwordOld.getValue(),passwordNew1.getValue(),passwordNew2.getValue())){
                ui.getSession().close();
                ui.getUI().getPage().reload();
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()), Notification.Type.ERROR_MESSAGE, Position.TOP_CENTER).show(ui.getPage());
        }
    }

    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(new Panel());
    }
}
