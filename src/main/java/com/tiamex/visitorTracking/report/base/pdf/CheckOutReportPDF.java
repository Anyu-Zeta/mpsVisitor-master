package com.tiamex.visitorTracking.report.base.pdf;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.utils.Utils;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CheckOutReportPDF extends BasePDF{
    
    private final Properties language;
    private final Company company;
    private final LocalDateTime startDate;
    private final LocalDateTime endDate;
    private final String timeZone;
    private final String quickSearch;
    
    private final SimpleDateFormat dateFormat;
    private final SimpleDateFormat dateTimeFormat;
    private final DateTimeFormatter formatter;
    
    public CheckOutReportPDF(Company company,LocalDateTime startDate,LocalDateTime endDate,Properties language,String timeZone,String quickSearch) throws Exception{
        this.language = language;
        this.company = company;
        this.startDate = startDate;
        this.endDate = endDate;
        this.timeZone = timeZone;
        this.quickSearch = quickSearch;
        
        dateFormat = new SimpleDateFormat(language.getProperty("generalOptions.formatDate"));
        dateTimeFormat = new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime"));
        formatter = DateTimeFormatter.ofPattern(language.getProperty("generalOptions.formatDate"));
        
        create();
    }
    
    @Override
    protected void create() throws Exception{
        try{
            document = new Document();
                document.setMargins(15,15,15,15);
                document.setPageSize(PageSize.LETTER.rotate());
                document.addCreationDate();
                document.addTitle(language.getProperty("checkOutReportPDF.title"));
            PdfWriter writer = PdfWriter.getInstance(document,pdfFile);
            document.open();
            
            String period = language.getProperty("checkOutReportPDF.period");
                period = period.replace(":startDate",startDate.format(formatter));
                period = period.replace(":endDate",endDate.format(formatter));
            
            PdfPTable tableTitle = new PdfPTable(new float[]{2f,1f});
                tableTitle.setWidthPercentage(95);
                tableTitle.setHorizontalAlignment(Element.ALIGN_CENTER);
                tableTitle.addCell(elementsPDF.getCell(company.getCompanyName(),format.getFontTitleBold(),Rectangle.NO_BORDER,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                List<String> text = new ArrayList<>();
                    text.add(language.getProperty("checkOutReportPDF.title").toUpperCase());
                    text.add(period);
                List<Font> font = new ArrayList<>();
                    font.add(format.getFontTitleBold());
                    font.add(format.getFontSubtitleBold());
               tableTitle.addCell(elementsPDF.getCell(text, font,Rectangle.NO_BORDER,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
            document.add(tableTitle);
            document.add(elementsPDF.getParagraph("\n".toUpperCase(),format.getFontTitleBold(),Element.ALIGN_CENTER));
            
            PdfPTable tableAccessLog = new PdfPTable(new float[]{1f,1f,1f,1f,1f,1f,1f});
                tableAccessLog.setWidthPercentage(95);
                tableAccessLog.setHorizontalAlignment(Element.ALIGN_CENTER);
                tableAccessLog.addCell(elementsPDF.getCell(language.getProperty("checkOutReportPDF.tableColum1"),format.getFontSubtitleBold(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                tableAccessLog.addCell(elementsPDF.getCell(language.getProperty("checkOutReportPDF.tableColum2"),format.getFontSubtitleBold(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                tableAccessLog.addCell(elementsPDF.getCell(language.getProperty("checkOutReportPDF.tableColum3"),format.getFontSubtitleBold(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                tableAccessLog.addCell(elementsPDF.getCell(language.getProperty("checkOutReportPDF.tableColum4"),format.getFontSubtitleBold(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                tableAccessLog.addCell(elementsPDF.getCell(language.getProperty("checkOutReportPDF.tableColum5"),format.getFontSubtitleBold(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                tableAccessLog.addCell(elementsPDF.getCell(language.getProperty("checkOutReportPDF.tableColum6"),format.getFontSubtitleBold(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                tableAccessLog.addCell(elementsPDF.getCell(language.getProperty("checkOutReportPDF.tableColum7"),format.getFontSubtitleBold(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                
                List<AccessLog> list = com.tiamex.visitorTracking.view.utils.Element.getUI().getControllerAccessLog().getRepository().getListReportCheckOut(
                    company.getId()
                    ,Utils.getLocalDateTimeUniversalZone(startDate,timeZone,Utils.UNIVERSAL)
                    ,Utils.getLocalDateTimeUniversalZone(endDate,timeZone,Utils.UNIVERSAL)
                    ,quickSearch+"%"
                );
                for(AccessLog objAccessLog:list){
                    tableAccessLog.addCell(elementsPDF.getCell(objAccessLog.getCheckInDate(timeZone)==null?"":dateTimeFormat.format(objAccessLog.getCheckInDate(timeZone)),format.getFontTextSimple(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                    tableAccessLog.addCell(elementsPDF.getCell(objAccessLog.getCheckOutDate(timeZone)==null?"":dateTimeFormat.format(objAccessLog.getCheckOutDate(timeZone)),format.getFontTextSimple(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                    tableAccessLog.addCell(elementsPDF.getCell(objAccessLog.getVisitorName(),format.getFontTextSimple(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                    tableAccessLog.addCell(elementsPDF.getCell(objAccessLog.getHostName(),format.getFontTextSimple(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                    tableAccessLog.addCell(elementsPDF.getCell(objAccessLog.getSubject(),format.getFontTextSimple(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                    tableAccessLog.addCell(elementsPDF.getCell(objAccessLog.getHostLocation(),format.getFontTextSimple(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                    tableAccessLog.addCell(elementsPDF.getCell(objAccessLog.getObjBadge().getName(),format.getFontTextSimple(),Rectangle.BOX,1,1,Element.ALIGN_CENTER,Element.ALIGN_MIDDLE));
                }
            document.add(tableAccessLog);
        }catch(DocumentException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            throw ex;
        }finally{
            document.close();
        }
    }
}
