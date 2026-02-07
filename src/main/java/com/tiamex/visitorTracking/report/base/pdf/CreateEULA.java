package com.tiamex.visitorTracking.report.base.pdf;

import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.html.simpleparser.HTMLWorker;
import com.itextpdf.text.pdf.PdfWriter;
import com.tiamex.visitorTracking.VisitorTrackingApplication;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.nio.file.Files;
import java.util.Properties;

/*
@author cerimice
*/
public final class CreateEULA extends BasePDF{
    
    private final Properties language;
    
    public CreateEULA(Properties language) throws Exception{
        this.language = language;
        create();
    }
    
    @Override
    protected void create() throws Exception{
        document = new Document();
            document.setMargins(10,10,10,10);
            document.setPageSize(PageSize.LETTER);
            document.addCreationDate();
            PdfWriter writer = PdfWriter.getInstance(document,pdfFile);
            document.open();
        
        String eula = "";
        try{for(String cad:Files.readAllLines(new File(VisitorTrackingApplication.getBaseDir()+"/legal/"+language.getProperty("generalOptions.nameLanguage")+"/eula.leg").toPath())){eula += cad;}}catch (IOException ex){eula = "Problems on load data";}
        HTMLWorker htmlWorker = new HTMLWorker(document);
            htmlWorker.parse(new StringReader(eula));
        document.close();
    }
    
    public static void main(String[] args) throws Exception{
    }
}
