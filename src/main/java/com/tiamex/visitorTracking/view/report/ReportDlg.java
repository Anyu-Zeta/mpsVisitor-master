package com.tiamex.visitorTracking.view.report;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.DateTimeField;
import com.vaadin.ui.Grid;
import com.vaadin.ui.Panel;
import com.vaadin.ui.TextField;
import com.vaadin.ui.themes.ValoTheme;
import java.util.Properties;

/* @author cerimice */
public abstract class ReportDlg<T> extends Panel{
    
    protected VisitorTrackingUI ui;
    protected Properties language;
    
    protected TextField quickSearch;
    protected DateTimeField startDate;
    protected DateTimeField endDate;
    protected Button search;
    protected Grid<T> results;
    
    protected Button createPDF;
    
    public ReportDlg(){
        initDlg();
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        quickSearch = new TextField();
            Element.cfgComponent(quickSearch,language.getProperty("reportDlg.quickSearch"));
            quickSearch.addValueChangeListener(event -> {eventButtonSearch();});
        startDate = new DateTimeField();
            Element.cfgComponent(startDate,language.getProperty("reportDlg.startDate"));
            startDate.setDateFormat(language.getProperty("generalOptions.formatDateTime"));
            startDate.addValueChangeListener(event -> {eventButtonSearch();});
        endDate = new DateTimeField();
            Element.cfgComponent(endDate,language.getProperty("reportDlg.endDate"));
            endDate.setDateFormat(language.getProperty("generalOptions.formatDateTime"));
            endDate.setValue(Utils.getLocalDateTimeZoneTime(ui.getTimeZone()).withHour(23).withMinute(59).withSecond(59));
            startDate.setValue(endDate.getValue().minusDays(7).withHour(0).withMinute(0).withSecond(0));
            endDate.addValueChangeListener(event -> {eventButtonSearch();});
        search = new Button(language.getProperty("reportDlg.buttonSearch"));
            Element.cfgComponent(search);
            search.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            search.addClickListener(event -> {eventButtonSearch();});
        results = new Grid<>();
            Element.cfgComponent(results);
            results.setHeight(Element.windowHeightPx(150)+"px");
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_RIGHT);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,6,6).withComponent(quickSearch);
            row1.addColumn().withDisplayRules(12,12,3,3).withComponent(startDate);
            row1.addColumn().withDisplayRules(12,12,3,3).withComponent(endDate);
            row1.addColumn().withDisplayRules(12,12,3,3).withComponent(search);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(results);
        
        createPDF = new Button(language.getProperty("reportDlg.buttonCreatePdf"));
            Element.cfgComponent(createPDF);
            createPDF.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            createPDF.addClickListener(event -> {eventButtonCreatePDF();});
        ResponsiveRow reports = content.addRow().withAlignment(Alignment.BOTTOM_RIGHT);
            Element.cfgLayoutComponent(reports,true,true);
            reports.addColumn().withDisplayRules(12,6,4,3).withComponent(createPDF);
        
        this.setContent(content);
        this.setCaption("");
        this.addStyleName(ExtrasCSS.PANEL_FRIENDLY);
        this.setHeight(Element.windowHeightPx());
        eventButtonSearch();
    }
    
    public void updateDlg(){eventButtonSearch();}
    
    protected abstract void eventButtonSearch();
    protected abstract void eventButtonCreatePDF();
}