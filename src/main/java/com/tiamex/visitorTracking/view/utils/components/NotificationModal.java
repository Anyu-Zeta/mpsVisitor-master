package com.tiamex.visitorTracking.view.utils.components;

import com.tiamex.visitorTracking.view.utils.Element;
import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.vaadin.shared.ui.ContentMode;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Label;
import com.vaadin.ui.Window;
import com.vaadin.ui.themes.ValoTheme;
import java.util.Properties;

/*
@author cerimice
@Company Tiamex
*/

public class NotificationModal extends Window{
    
    protected VisitorTrackingUI ui;
    protected Properties language;
    
    private Label message;
    public void setMessage(String value){message.setValue(value);}
    
    private Button accept;
    
    public void setTitle(String value){this.setCaption(value);}
    
    public NotificationModal(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        initDlg();
    }
    
    private void initDlg(){
        ResponsiveLayout contenido = new ResponsiveLayout();
        
        message = new Label("",ContentMode.HTML);
            Element.cfgComponent(message);
            message.addStyleName(ValoTheme.LABEL_H2);
            message.addStyleName(ValoTheme.LABEL_BOLD);
            message.addStyleName(ValoTheme.TEXTFIELD_ALIGN_CENTER);
        ResponsiveRow row1 = contenido.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            row1.setMargin(true);
            row1.setHorizontalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row1.setVerticalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(message);
        
        accept = new Button(language.getProperty("notificationModal.buttonAccept"));
            Element.cfgComponent(accept);
            accept.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            accept.addClickListener((Button.ClickEvent event) -> {eventButtonAccept();});
        ResponsiveRow row2 = contenido.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            row2.setMargin(true);
            row2.setHorizontalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row2.setVerticalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row2.addColumn().withDisplayRules(12,6,4,3).withComponent(accept);
        
        this.setContent(contenido);
        this.setCaptionAsHtml(true);
        this.setCaption(language.getProperty("notificationModal.caption"));
        this.setModal(true);
        this.setWidth("75%");
        this.setHeight("200px");
    }
    
    private void eventButtonAccept(){
        this.close();
    }
}
