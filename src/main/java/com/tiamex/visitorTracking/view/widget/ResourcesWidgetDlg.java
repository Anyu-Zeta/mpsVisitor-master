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

public class ResourcesWidgetDlg extends Panel{
    
    private VisitorTrackingUI ui;
    private Properties language;
    
    public ResourcesWidgetDlg(){
        initDlg();
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        
        ResponsiveLayout content = new ResponsiveLayout();
            content.setWidth("100%");
        
        Button administration = new Button("<b>"+language.getProperty("resourcesWidgetDlg.administration")+"</b>");
            Element.cfgComponent(administration);
            administration.addStyleNames(ValoTheme.BUTTON_PRIMARY);
            administration.setIcon(VaadinIcons.TOOLS);
            administration.addClickListener((event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getAdminDlg());});
        ResponsiveRow rowContent = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(rowContent,true,false);
            rowContent.addColumn().withDisplayRules(12,12,12,12).withComponent(administration);
        
        VerticalLayout mainContent = new VerticalLayout();
            Element.cfgLayoutComponent(mainContent,true,true);
            mainContent.addComponent(content);
            mainContent.setComponentAlignment(content,Alignment.TOP_CENTER);
        
        setContent(mainContent);
        addStyleName(ExtrasCSS.PANEL_FRIENDLY);
        setCaptionAsHtml(true);
        setCaption(language.getProperty("resourcesWidgetDlg.caption"));
    }
}
