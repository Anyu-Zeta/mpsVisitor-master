package com.tiamex.visitorTracking.report.base.pdf;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.BarcodeQRCode;
import com.itextpdf.text.pdf.PdfWriter;
import com.tiamex.visitorTracking.persistence.model.CheckPoint;
import com.tiamex.visitorTracking.utils.Utils;
import java.util.Properties;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CreateCodeQR extends BasePDF{
    
    private final CheckPoint checkPoint;
    private final Properties language;
    
    public CreateCodeQR(Properties language,CheckPoint checkPoint) throws Exception{
        this.checkPoint = checkPoint;
        this.language = language;
        create();
    }

    @Override
    protected void create() throws Exception{
        try{
            document = new Document();
                document.setMargins(15,15,15,15);
                document.setPageSize(PageSize.LETTER.rotate());
                document.addCreationDate();
                document.addTitle(language.getProperty("createCodeQR.title"));
            PdfWriter writer = PdfWriter.getInstance(document,pdfFile);
            document.open();
            
            document.add(elementsPDF.getParagraph(checkPoint.getName(),format.getFontTitleBold(),Element.ALIGN_CENTER));
            document.add(elementsPDF.getParagraph(checkPoint.getDescription(),format.getFontSmallSimple(),Element.ALIGN_CENTER));
            document.add(elementsPDF.getParagraph(checkPoint.getObjCompany().getCompanyName(),format.getFontSubtitleBold(),Element.ALIGN_CENTER));
            
            BarcodeQRCode barcodeQRCode = new BarcodeQRCode(checkPoint.getId()+"",10_000,10_000,null);
            Image codeQrImage = barcodeQRCode.getImage();
                codeQrImage.scaleAbsolute(500,500);
                codeQrImage.setAlignment(Element.ALIGN_CENTER);
            document.add(codeQrImage);
            
        }catch(DocumentException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            throw ex;
        }finally{
            document.close();
        }
    }
}
