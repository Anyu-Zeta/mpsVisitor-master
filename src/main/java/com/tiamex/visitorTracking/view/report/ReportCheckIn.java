package com.tiamex.visitorTracking.view.report;

import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.report.base.pdf.CheckInReportPDF;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.accessLog.AccessLogInformationWin;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.ShowPDFDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.StreamResource;
import com.vaadin.ui.Button;
import com.vaadin.ui.renderers.DateRenderer;
import com.vaadin.ui.themes.ValoTheme;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

/* @author cerimice */
public class ReportCheckIn extends ReportDlg<AccessLog>{
    
    public ReportCheckIn(){
        initDlg();
    }
    
    private void initDlg(){
        results.addComponentColumn(this::buildButtonCheckOut).setMaximumWidth(100);
        results.addComponentColumn(this::buildButtonViewInfo).setMaximumWidth(100);
        results.addComponentColumn(this::buildButtonViewAttachments).setMaximumWidth(100);
        results.addColumn(this::getCheckInDate,new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("reportCheckIn.gridColumCheckInDate"));
        results.addColumn(this::getCheckOutDate,new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("reportCheckIn.gridColumCheckOutDate"));
        results.addColumn(AccessLog::getVisitorName).setCaption(language.getProperty("reportCheckIn.gridColumVisitorName"));
        results.addColumn(AccessLog::getHostName).setCaption(language.getProperty("reportCheckIn.gridColumHostName"));
        results.addColumn(AccessLog::getSubject).setCaption(language.getProperty("reportCheckIn.gridColumSubject"));
        results.addColumn(AccessLog::getHostLocation).setCaption(language.getProperty("reportCheckIn.gridColumLocation"));
        results.addColumn(AccessLog::getObjBadge).setCaption(language.getProperty("reportCheckIn.gridColumBadge"));
        
        this.setCaption(language.getProperty("reportCheckIn.caption"));
    }
    
    private Date getCheckInDate(AccessLog obj){return obj.getCheckInDate(ui.getTimeZone());}
    private Date getCheckOutDate(AccessLog obj){return obj.getCheckOutDate(ui.getTimeZone());}
    
    private Button buildButtonCheckOut(AccessLog obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            if(obj.getCheckOut() == null){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.setEnabled(obj.getCheckOut()==null);
            component.addClickListener(event -> {
                try{
                    ui.getControllerAccessLog().createCheckOut(obj);
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonViewInfo(AccessLog obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setIcon(VaadinIcons.EYE);
            component.addClickListener(event -> {
                try{
                    ui.addWindow(new AccessLogInformationWin(obj.getId()));
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonViewAttachments(AccessLog obj){
        Button component = new Button(""+obj.getListAccessLogAttachments().size());
            Element.cfgComponent(component);
            component.setEnabled(false);
            component.setIcon(VaadinIcons.PAPERCLIP);
            component.addClickListener(event -> {});
        return component;
    }

    @Override
    protected void eventButtonSearch(){
        try{
            List<AccessLog> items = ui.getControllerAccessLog().getRepository().getListReportCheckIn(
                    ui.getCompany().getId()
                    ,Utils.getLocalDateTimeUniversalZone(startDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL)
                    ,Utils.getLocalDateTimeUniversalZone(endDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL)
                    ,quickSearch.getValue()+"%");
            results.setItems(items);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
        }
    }

    @Override
    protected void eventButtonCreatePDF(){
        try{
            ui.addWindow(new ShowPDFDlg(new StreamResource(new CheckInReportPDF(ui.getCompany(),startDate.getValue(),endDate.getValue(),language,ui.getTimeZone(),quickSearch.getValue()),(Utils.getFormatIdLong()+".pdf").replace(" ", ""))));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
        }
    }
    
}
