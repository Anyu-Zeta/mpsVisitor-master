package com.tiamex.visitorTracking.view.widget;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Panel;
import com.vaadin.ui.VerticalLayout;
import com.vaadin.ui.themes.ValoTheme;
import java.util.Properties;

/**
 * @author cerimice
 */

public class ResourcesHostWidgetDlg extends Panel{
    
    private VisitorTrackingUI ui;
    private Properties language;
    
    public ResourcesHostWidgetDlg(){
        initDlg();
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        
        ResponsiveLayout content = new ResponsiveLayout();
            content.setWidth("100%");
        
        Button apppointments = new Button("<b>"+language.getProperty("resourcesHostWidgetDlg.apppointments")+"</b>");
            Element.cfgComponent(apppointments);
            apppointments.addStyleNames(ValoTheme.BUTTON_PRIMARY);
            apppointments.setIcon(VaadinIcons.TOOLS);
            apppointments.addClickListener((event) -> {ui.getFactoryView().getMainPanelHost().setMainContent(ui.getFactoryView().getAppointmentDlg());});
        Button credentials = new Button("<b>"+language.getProperty("resourcesHostWidgetDlg.credentials")+"</b>");
            Element.cfgComponent(credentials);
            credentials.addStyleNames(ValoTheme.BUTTON_PRIMARY);
            credentials.setIcon(VaadinIcons.CREDIT_CARD);
            credentials.addClickListener((event) -> {ui.getFactoryView().getMainPanelHost().setMainContent(ui.getFactoryView().getCredentialDlg());});            
        ResponsiveRow rowContent = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(rowContent,true,false);
            rowContent.addColumn().withDisplayRules(12,12,12,12).withComponent(apppointments);
            rowContent.addColumn().withDisplayRules(12,12,12,12).withComponent(credentials);
        
        VerticalLayout mainContent = new VerticalLayout();
            Element.cfgLayoutComponent(mainContent,true,true);
            mainContent.addComponent(content);
            mainContent.setComponentAlignment(content,Alignment.TOP_CENTER);
        
        setContent(mainContent);
        addStyleName(ExtrasCSS.PANEL_FRIENDLY);
        setCaptionAsHtml(true);
        setCaption(language.getProperty("resourcesHostWidgetDlg.caption"));
    }
}
