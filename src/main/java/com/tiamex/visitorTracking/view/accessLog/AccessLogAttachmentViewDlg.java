package com.tiamex.visitorTracking.view.accessLog;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.AccessLogAttachment;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.vaadin.server.FileResource;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Image;
import java.io.File;
import java.util.logging.Logger;

/** @author cerimice **/
public final class AccessLogAttachmentViewDlg extends TemplateModalWin{
    
    private Image image;
    
    public AccessLogAttachmentViewDlg(long id){
        initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        delete.setVisible(false);
        accept.setVisible(false);
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        image = new Image();
            Element.cfgComponent(image);
        ResponsiveRow imageRow = content.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(imageRow,true,true);
            imageRow.addColumn().withDisplayRules(12,12,12,12).withComponent(image);
        
        setWidth("50%");
        contentLayout.addComponent(content);
    }

    @Override
    protected void loadData(long id){
        try{
            AccessLogAttachment obj = ui.getControllerAccessLogAttachment().getRepository().getOne(id);
            FileResource fileResource = new FileResource(new File(ui.getBaseDir()+"/media/accessLog/attachment/"+obj.getDescription()));
            image.setSource(fileResource);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override protected void buttonDeleteEvent(){}
    @Override protected void buttonAcceptEvent(){}
    
    @Override
    protected void buttonCancelEvent(){
        close();
    }
    
}
