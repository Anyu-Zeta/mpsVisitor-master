package com.tiamex.visitorTracking.view.report;

import com.tiamex.visitorTracking.persistence.model.CheckPointRecord;
import com.tiamex.visitorTracking.report.base.pdf.CheckInReportPDF;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.ShowPDFDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.ExternalResource;
import com.vaadin.server.StreamResource;
import com.vaadin.ui.Button;
import com.vaadin.ui.Link;
import com.vaadin.ui.renderers.DateRenderer;
import com.vaadin.ui.themes.ValoTheme;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

/* @author cerimice */
public class ReportCheckPoints extends ReportDlg<CheckPointRecord>{
    
    public ReportCheckPoints(){
        initDlg();
    }
    
    private void initDlg(){
        results.addColumn(this::getCheckDate,new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("reportCheckPointRecord.gridColumCheckDate"));
        results.addColumn(CheckPointRecord::getObjCheckPoint).setCaption(language.getProperty("reportCheckPointRecord.gridColumCheckPoint"));
        results.addColumn(CheckPointRecord::getObjDevice).setCaption(language.getProperty("reportCheckPointRecord.gridColumDevice"));
        results.addComponentColumn(this::buildButtonLocation).setCaption("Location").setMaximumWidth(100);
        results.addColumn(CheckPointRecord::getLat).setCaption(language.getProperty("reportCheckPointRecord.gridColumLat"));
        results.addColumn(CheckPointRecord::getLon).setCaption(language.getProperty("reportCheckPointRecord.gridColumLon"));
        
        
        this.setCaption(language.getProperty("reportCheckPointRecord.caption"));
    }
    
    private Date getCheckDate(CheckPointRecord obj){return obj.getCheckDate(ui.getTimeZone());}
    
    @Override
    protected void eventButtonSearch(){
        try{
            List<CheckPointRecord> items = ui.getControllerCheckPointRecord().getRepository().getListCheckPointRecord(
                ui.getCompany().getId()
                ,Utils.getLocalDateTimeUniversalZone(startDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL)
                ,Utils.getLocalDateTimeUniversalZone(endDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL)
            );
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
    
    
    private Link buildButtonLocation(CheckPointRecord obj){
        Link component = new Link("GPS",
                    new ExternalResource("http://maps.google.com/maps?&z=15&mrt=yp&t=k&q="+obj.getLat()+"+"+obj.getLon()));
            component.setIcon(VaadinIcons.MAP_MARKER);
            component.setTargetName("_blank");
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            
       
        return component;
    }
    
}
