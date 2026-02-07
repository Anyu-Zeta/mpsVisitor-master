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

public class ReportsWidgetDlg extends Panel{
    
    private VisitorTrackingUI ui;
    private Properties language;
    
    public ReportsWidgetDlg(){
        initDlg();
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        
        ResponsiveLayout content = new ResponsiveLayout();
            content.setWidth("100%");
        
        Button reportCheckIn = new Button("<b>"+language.getProperty("reportsWidgetDlg.reportCheckIn")+"</b>");
            Element.cfgComponent(reportCheckIn);
            reportCheckIn.addStyleNames(ValoTheme.BUTTON_PRIMARY);
            reportCheckIn.setIcon(VaadinIcons.ANGLE_DOUBLE_UP);
            reportCheckIn.addClickListener((event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getReportCheckIn());});
        Button reportCheckOut = new Button("<b>"+language.getProperty("reportsWidgetDlg.reportCheckOut")+"</b>");
            Element.cfgComponent(reportCheckOut);
            reportCheckOut.addStyleNames(ValoTheme.BUTTON_PRIMARY);
            reportCheckOut.setIcon(VaadinIcons.ANGLE_DOUBLE_DOWN);
            reportCheckOut.addClickListener((event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getReportCheckOut());});
        Button reportCheckPoints = new Button("<b>"+language.getProperty("reportsWidgetDlg.reportCheckPoints")+"</b>");
            Element.cfgComponent(reportCheckPoints);
            reportCheckPoints.addStyleNames(ValoTheme.BUTTON_PRIMARY);
            reportCheckPoints.setIcon(VaadinIcons.FLAG);
            reportCheckPoints.addClickListener((event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getReportCheckPoints());});
        ResponsiveRow rowContent = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(rowContent,true,false);
            rowContent.addColumn().withDisplayRules(12,12,12,12).withComponent(reportCheckIn);
            rowContent.addColumn().withDisplayRules(12,12,12,12).withComponent(reportCheckOut);
            rowContent.addColumn().withDisplayRules(12,12,12,12).withComponent(reportCheckPoints);
        
        VerticalLayout mainContent = new VerticalLayout();
            Element.cfgLayoutComponent(mainContent,true,true);
            mainContent.addComponent(content);
            mainContent.setComponentAlignment(content,Alignment.TOP_CENTER);
        
        setContent(mainContent);
        addStyleName(ExtrasCSS.PANEL_FRIENDLY);
        setCaptionAsHtml(true);
        setCaption(language.getProperty("reportsWidgetDlg.caption"));
    }
}
