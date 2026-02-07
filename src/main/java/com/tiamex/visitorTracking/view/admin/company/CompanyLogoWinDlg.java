package com.tiamex.visitorTracking.view.admin.company;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.tiamex.visitorTracking.view.utils.components.FileUploadProgress;
import com.tiamex.visitorTracking.view.utils.components.FileUploadReceiver;
import com.vaadin.shared.Position;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Image;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Upload;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.logging.Logger;

/**
 * @author cerimice
 * @company tiamex
 */
public final class CompanyLogoWinDlg extends TemplateModalWin{
    
    private final long companyId;
    
    private FileUploadReceiver receiver;
    private FileUploadProgress progress;
    private Upload upload;
    private Image image;
    
    public CompanyLogoWinDlg(long companyId){
        this.companyId = companyId;
        initDlg();
        loadData(this.companyId);
    }
    
    private void initDlg(){
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        delete.setCaption(language.getProperty("companyLogotWin.deleteButton"));
        
        upload = new Upload();
            receiver = new FileUploadReceiver();
            progress = new FileUploadProgress(upload);
            upload.addProgressListener(progress);
            Element.cfgComponent(upload,language.getProperty("companyLogotWin.updloadImage"));
            upload.setReceiver(receiver);
            upload.setAcceptMimeTypes("image/png");
            upload.addSucceededListener((event) -> {loadImage();});
            upload.addFinishedListener(event -> {Element.makeNotification(language.getProperty("companyLogotWin.updloadFinishMessage"),Notification.Type.HUMANIZED_MESSAGE,Position.TOP_CENTER).show(ui.getPage());});
        image = new Image();
            Element.cfgComponent(image);
        ResponsiveRow rowCompanyLogo = content.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            Element.cfgLayoutComponent(rowCompanyLogo,true,true);
            rowCompanyLogo.addColumn().withDisplayRules(12,12,12,12).withComponent(upload);
            rowCompanyLogo.addColumn().withDisplayRules(12,12,12,12).withComponent(image);
        
        contentLayout.addComponent(content);
        setCaption(language.getProperty("companyLogotWin.caption"));
        setWidth("50%");
    }

    @Override
    protected void loadData(long id){
        try{
            Element.loadImage(image,ui.getBaseDir()+"/company/logo/logoCompany"+companyId+".png","images/logo/logoH50.png");
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonDeleteEvent(){
        try{
            File file = new File(ui.getBaseDir()+"/company/logo/logoCompany"+companyId+".png");
            if(file.exists()){file.delete();}
            Element.makeNotification(language.getProperty("companyLogotWin.restoredLogoMessage"),Notification.Type.WARNING_MESSAGE,Position.TOP_CENTER).show(ui.getPage());
            loadData(id);
            ui.getFactoryView().getMainPanel().updateLogoCompany();
            close();
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Files.move(receiver.getFile().toPath(),new File(ui.getBaseDir()+"/company/logo/logoCompany"+companyId+".png").toPath(),StandardCopyOption.REPLACE_EXISTING);
            close();
        }catch(IOException ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonCancelEvent(){
        close();
    }
    
    private void loadImage(){
        Element.loadImage(image,receiver.getFile().getPath(),"images/icons/admin/carrier.png");
    }
    
}
