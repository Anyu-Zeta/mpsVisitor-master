package com.tiamex.visitorTracking.view.admin.company;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyNote;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextArea;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CompanyNoteModal extends TemplateModalWin{
    private long idCompany;
    
    private TextArea note;
    
    public CompanyNoteModal(Company company){
        idCompany = company.getId();
        initDlg();
    }
    
    public CompanyNoteModal(long id){
        initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        delete.setVisible(false);
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        note = new TextArea();
            Element.cfgComponent(note,language.getProperty("companyNoteModal.textareaNote"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(note);

        try{
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        this.contentLayout.addComponent(content);
        setCaption(language.getProperty("companyNoteModal.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            CompanyNote obj = ui.getControllerCompanyNote().getRepository().getOne(id);
                this.id = obj.getId();
                idCompany = obj.getCompany();
                note.setValue(obj.getNote());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void buttonAcceptEvent(){
        try{
            CompanyNote obj = new CompanyNote();
                obj.setId(this.id);
                obj.setCompany(idCompany);
                obj.setUser(ui.getUser().getId());
                obj.setDate(Utils.getDateUniversal());
                obj.setNote(note.getValue());
            obj = ui.getControllerCompanyNote().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("companyNoteModal.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCompanyDlg());
                close();
                ui.addWindow(new CompanyNoteWin(idCompany));
            }
        }catch(Exception ex){
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonCancelEvent(){
        close();
    }
    
    @Override protected void buttonDeleteEvent(){}
}
