package com.tiamex.visitorTracking.view.admin.blackList;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.BlackList;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.tiamex.visitorTracking.view.utils.components.FileUploadProgress;
import com.tiamex.visitorTracking.view.utils.components.FileUploadReceiver;
import com.vaadin.server.FileResource;
import com.vaadin.server.Resource;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Image;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextArea;
import com.vaadin.ui.TextField;
import com.vaadin.ui.Upload;
import java.io.File;
import java.time.LocalDateTime;
import java.util.logging.Logger;

/** @author cerimice **/
public final class BlackListModalDlg extends TemplateModalDlg{
    
    private FileUploadReceiver receiverAttachment;
    private FileUploadProgress progressAttachment;
    
    private CheckBox active;
    private Image image;
    private Upload uploadAttachment;
    private TextField name;
    private TextArea observation;
    
    public BlackListModalDlg(){
        this.initDlg();
    }
    
    public BlackListModalDlg(long id){
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        active = new CheckBox();
            active.setValue(true);
        image = new Image();
            image.setHeight("150px");
            Element.loadImage(image,ui.getBaseDir()+"/blackList/blacklist0.png","images/icons/admin/blackList.png");
        uploadAttachment = new Upload();
            receiverAttachment = new FileUploadReceiver();
            progressAttachment = new FileUploadProgress(uploadAttachment);
            Element.cfgComponent(uploadAttachment);
            uploadAttachment.setAcceptMimeTypes("image/png");
            uploadAttachment.setReceiver(receiverAttachment);
            uploadAttachment.addProgressListener(progressAttachment);
            uploadAttachment.setButtonCaption(language.getProperty("blackListModalDlg.captionButtonAddAttachment"));
            uploadAttachment.addSucceededListener((event) -> {changeImage();});
        ResponsiveLayout imageLayout = new ResponsiveLayout();
            Element.cfgLayoutComponent(imageLayout);
            ResponsiveRow imageLayoutRow1 = imageLayout.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(imageLayoutRow1,true,false);
                imageLayoutRow1.addColumn().withDisplayRules(12,12,12,12).withComponent(image);
                imageLayoutRow1.addColumn().withDisplayRules(12,12,12,12).withComponent(uploadAttachment);
            
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("blackListModalDlg.textfieldName"));
            name.setRequiredIndicatorVisible(true);
        observation = new TextArea();
            Element.cfgComponent(observation,language.getProperty("blackListModalDlg.textareaObservation"));
            observation.setRequiredIndicatorVisible(true);
        ResponsiveLayout fieldLayout = new ResponsiveLayout();
            Element.cfgLayoutComponent(fieldLayout);
            ResponsiveRow fieldLayoutRow1 = fieldLayout.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(fieldLayoutRow1,true,false);
                fieldLayoutRow1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
                fieldLayoutRow1.addColumn().withDisplayRules(12,12,12,12).withComponent(observation);
                
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,6,4,2).withComponent(imageLayout);
            row1.addColumn().withDisplayRules(12,6,8,10).withComponent(fieldLayout);
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("blackListModalDlg.caption"));
    }
    
    private void changeImage(){
        Resource resource = new FileResource(new File(receiverAttachment.getFile().getPath()));
        image.setSource(resource);
    }
    
    @Override
    protected void loadData(long id){
        try{
            BlackList obj = ui.getControllerBlackList().getRepository().findById(id).get();
                this.id = obj.getId();
                active.setValue(obj.isActive());
                name.setValue(obj.getName());
                observation.setValue(obj.getObservation());
                Element.loadImage(image,ui.getBaseDir()+"/blackList/blacklist"+id+".png","images/icons/admin/blackList.png");
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            BlackList obj = new BlackList();
                obj.setId(id);
                obj.setActive(active.getValue());
                obj.setName(name.getValue());
                obj.setObservation(observation.getValue());
                obj.setCompany(ui.getCompany().getId());
                obj.setUser(ui.getUser().getId());
                obj.setCreationDate(LocalDateTime.now());
            if(receiverAttachment.getFile() == null && id == 0){
                Element.makeNotification(language.getProperty("blackListModalDlg.noFileSelectedMessage"),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
                return;
            }
            obj = ui.getControllerBlackList().save(obj);
            if(obj != null){
                
                if(receiverAttachment.getFile() != null){
                    Utils.converImagetFormat(receiverAttachment.getFile().getPath(),ui.getBaseDir()+"/blackList/blacklist"+obj.getId()+".png");
                }
                Element.makeNotification(language.getProperty("blackListModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getBlackListDlg());
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getBlackListDlg());
    }
}
