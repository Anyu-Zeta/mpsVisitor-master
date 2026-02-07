package com.tiamex.visitorTracking.report.base.pdf;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.BarcodeQRCode;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfWriter;
import com.tiamex.visitorTracking.VisitorTrackingApplication;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.Credential;
import com.tiamex.visitorTracking.utils.Utils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CredentialReportPDF extends BasePDF{
    
    private final Properties language;
    private final Company company;
    private final Credential credential;
        
    private final SimpleDateFormat dateFormat;
    private final SimpleDateFormat dateTimeFormat;
    private final DateTimeFormatter formatter;
    
    public CredentialReportPDF(Company company,Properties language,Credential credential) throws Exception{
        this.language = language;
        this.company = company;
        this.credential = credential;
        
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
                document.setPageSize(PageSize.A7);
                document.addCreationDate();
                document.addTitle(language.getProperty("credentialReportPDF.title"));
            PdfWriter writer = PdfWriter.getInstance(document,pdfFile);
            document.open();
            
            File fondo = new File(VisitorTrackingApplication.getBaseDir()+"/background/credential.png");
            Image fondoPagina = Image.getInstance(fondo.getPath());
                fondoPagina.scaleAbsolute(document.getPageSize());
                fondoPagina.setAbsolutePosition(0,0);
            PdfContentByte canvas = writer.getDirectContentUnder();
                canvas.addImage(fondoPagina);
            
            document.add(elementsPDF.getParagraph("\n".toUpperCase(),format.getFontTitleBold(),Element.ALIGN_CENTER));
            document.add(elementsPDF.getParagraph("\n".toUpperCase(),format.getFontTitleBold(),Element.ALIGN_CENTER));
            document.add(elementsPDF.getParagraph("\n".toUpperCase(),format.getFontTitleBold(),Element.ALIGN_CENTER));
            document.add(elementsPDF.getParagraph("\n".toUpperCase(),format.getFontTitleBold(),Element.ALIGN_CENTER));
            
            BarcodeQRCode barcodeQRCode = new BarcodeQRCode("mpsc:" + credential.getId()+"",10000,10000, null);
            Image codeQrImage = barcodeQRCode.getImage();
                codeQrImage.scaleAbsolute(100,100);
                codeQrImage.setAlignment(Element.ALIGN_CENTER);
            document.add(codeQrImage);
                        
            document.add(elementsPDF.getParagraph(language.getProperty("credentialReportPDF.subtitle"),format.getFontTitleSimple(),Element.ALIGN_CENTER));
            document.add(elementsPDF.getParagraph(company.getCompanyName(),format.getFontTitleBold(),Element.ALIGN_CENTER));
        }catch(DocumentException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            throw ex;
        }finally{
            document.close();
        }
    }
}
