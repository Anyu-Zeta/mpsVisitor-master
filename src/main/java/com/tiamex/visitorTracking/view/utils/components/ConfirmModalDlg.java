package com.tiamex.visitorTracking.view.utils.components;

import com.tiamex.visitorTracking.view.utils.Element;
import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Label;
import com.vaadin.ui.Window;
import com.vaadin.ui.themes.ValoTheme;
import java.util.Properties;

/**
@company tiamex
@author cerimice
**/
public abstract class ConfirmModalDlg extends Window{
    
    private VisitorTrackingUI ui;
    private Properties language;
    
    private Label message;
    private Button accept;
    private Button cancel;
    
    protected void setMessage(String text){
        message.setValue("<center>"+text+"</center>");
    }

    public ConfirmModalDlg(){
        initDlg();
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        
        ResponsiveLayout content = new ResponsiveLayout();
            content.setWidth("100%");
        
        message = new Label(language.getProperty("confirmModalDlg.labelMessage"));
            Element.cfgComponent(message);
            message.addStyleNames(ValoTheme.LABEL_BOLD,ValoTheme.LABEL_LARGE);
        accept = new Button(language.getProperty("confirmModalDlg.buttonAccept"));
            Element.cfgComponent(accept);
            accept.addStyleName(ValoTheme.BUTTON_PRIMARY);
            accept.addClickListener(event -> {eventButtonAccept();});
        cancel = new Button(language.getProperty("confirmModalDlg.buttonCancel"));
            Element.cfgComponent(cancel);
            cancel.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            cancel.addClickListener(event -> {eventButtonCancel();});
        ResponsiveRow row = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(row,true,true);
            row.addColumn().withDisplayRules(12,12,12,12).withComponent(message);
            row.addColumn().withDisplayRules(12,6,6,6).withComponent(accept);
            row.addColumn().withDisplayRules(12,6,6,6).withComponent(cancel);
        
        this.setContent(content);
        this.setCaption(language.getProperty("confirmModalDlg.caption"));
        this.setModal(true);
        this.setWidth("50%");
    }
    
    protected void eventButtonCancel(){close();}
    protected abstract void eventButtonAccept();
}