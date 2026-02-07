package com.tiamex.visitorTracking.view.admin.visitor;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfieldVisitor;
import com.tiamex.visitorTracking.persistence.model.Visitor;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter;

/** @author cerimice **/
/** @company tiamex **/

public final class VisitorModalDlg extends TemplateModalDlg{
    
    private TextField name;
    private TextField email;
    private TextField cellPhone;
    private CheckBox active;
    
    private TextField customfield01;
    private TextField customfield02;
    private TextField customfield03;
    private TextField customfield04;
    private TextField customfield05;
    private TextField customfield06;
    private TextField customfield07;
    private TextField customfield08;
    private TextField customfield09;
    private TextField customfield10;
    
    public VisitorModalDlg(){
        this.initDlg();
    }
    
    public VisitorModalDlg(long id){
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        name = new TextField();
            Element.cfgComponent(name,language.getProperty("visitorModalDlg.textfieldName"));
            name.setRequiredIndicatorVisible(true);
        email = new TextField();
            Element.cfgComponent(email,language.getProperty("visitorModalDlg.textfieldEmail"));
            email.setRequiredIndicatorVisible(true);
        cellPhone = new TextField();
            Element.cfgComponent(cellPhone,language.getProperty("userModalDlg.textfieldCellPhone"));
            CustomStringBlockFormatter.Options options = new CustomStringBlockFormatter.Options();
                options.setBlocks(3,3,4);
                options.setDelimiters("-","-");
                options.setNumericOnly(true);
            new CustomStringBlockFormatter(options).extend(cellPhone);
        active = new CheckBox();
            active.setValue(true);
            Element.cfgComponent(active,language.getProperty("visitorModalDlg.checkboxActive"));
        
        CompanyCustomfieldVisitor ccv = null;
        try{
            ccv = ui.getControllerCompanyCustomfieldVisitor().getRepository().getOne(ui.getCompany().getListCompanyCustomFieldVisitors().get(0).getId());
        }catch(Exception ex){
            ccv = new CompanyCustomfieldVisitor();
        }
        
        customfield01 =new TextField(); Element.cfgComponent(customfield01,ccv.getNameCustomfield01()); customfield01.setRequiredIndicatorVisible(ccv.isRequieredCustomfield01());
        customfield02 =new TextField(); Element.cfgComponent(customfield02,ccv.getNameCustomfield02()); customfield02.setRequiredIndicatorVisible(ccv.isRequieredCustomfield02());
        customfield03 =new TextField(); Element.cfgComponent(customfield03,ccv.getNameCustomfield03()); customfield03.setRequiredIndicatorVisible(ccv.isRequieredCustomfield03());
        customfield04 =new TextField(); Element.cfgComponent(customfield04,ccv.getNameCustomfield04()); customfield04.setRequiredIndicatorVisible(ccv.isRequieredCustomfield04());
        customfield05 =new TextField(); Element.cfgComponent(customfield05,ccv.getNameCustomfield05()); customfield05.setRequiredIndicatorVisible(ccv.isRequieredCustomfield05());
        customfield06 =new TextField(); Element.cfgComponent(customfield06,ccv.getNameCustomfield06()); customfield06.setRequiredIndicatorVisible(ccv.isRequieredCustomfield06());
        customfield07 =new TextField(); Element.cfgComponent(customfield07,ccv.getNameCustomfield07()); customfield07.setRequiredIndicatorVisible(ccv.isRequieredCustomfield07());
        customfield08 =new TextField(); Element.cfgComponent(customfield08,ccv.getNameCustomfield08()); customfield08.setRequiredIndicatorVisible(ccv.isRequieredCustomfield08());
        customfield09 =new TextField(); Element.cfgComponent(customfield09,ccv.getNameCustomfield09()); customfield09.setRequiredIndicatorVisible(ccv.isRequieredCustomfield09());
        customfield10 =new TextField(); Element.cfgComponent(customfield10,ccv.getNameCustomfield10()); customfield10.setRequiredIndicatorVisible(ccv.isRequieredCustomfield10());
        
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(name);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(email);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(cellPhone);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(active);
            if(ccv.isActiveCustomfield01()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield01);}
            if(ccv.isActiveCustomfield02()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield02);}
            if(ccv.isActiveCustomfield03()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield03);}
            if(ccv.isActiveCustomfield04()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield04);}
            if(ccv.isActiveCustomfield05()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield05);}
            if(ccv.isActiveCustomfield06()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield06);}
            if(ccv.isActiveCustomfield07()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield07);}
            if(ccv.isActiveCustomfield08()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield08);}
            if(ccv.isActiveCustomfield09()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield09);}
            if(ccv.isActiveCustomfield10()){row1.addColumn().withDisplayRules(12,12,12,12).withComponent(customfield10);}
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("visitorModalDlg.caption"));
        this.setCaptionAsHtml(true);
    }

    @Override
    protected void loadData(long id){
        try{
            Visitor obj = ui.getControllerVisitor().getRepository().findById(id).get();
                this.id = obj.getId();
                name.setValue(obj.getName());
                email.setValue(obj.getEmail());
                cellPhone.setValue(obj.getCellPhone());
                active.setValue(obj.isActive());
                customfield01.setValue(obj.getCustomField01());
                customfield02.setValue(obj.getCustomField02());
                customfield03.setValue(obj.getCustomField03());
                customfield04.setValue(obj.getCustomField04());
                customfield05.setValue(obj.getCustomField05());
                customfield06.setValue(obj.getCustomField06());
                customfield07.setValue(obj.getCustomField07());
                customfield08.setValue(obj.getCustomField08());
                customfield09.setValue(obj.getCustomField09());
                customfield10.setValue(obj.getCustomField10());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Visitor obj = new Visitor();
            if(this.id >= 0){obj.setId(id);}
            obj.setName(name.getValue());
            obj.setEmail(email.getValue());
            obj.setCellPhone(cellPhone.getValue());
            obj.setActive(active.getValue());
            obj.setCompany(ui.getCompany().getId());
            obj.setCustomField01(customfield01.getValue());
            obj.setCustomField02(customfield02.getValue());
            obj.setCustomField03(customfield03.getValue());
            obj.setCustomField04(customfield04.getValue());
            obj.setCustomField05(customfield05.getValue());
            obj.setCustomField06(customfield06.getValue());
            obj.setCustomField07(customfield07.getValue());
            obj.setCustomField08(customfield08.getValue());
            obj.setCustomField09(customfield09.getValue());
            obj.setCustomField10(customfield10.getValue());
            obj = ui.getControllerVisitor().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("visitorModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getVisitorDlg());
            }
        }catch(Exception ex){
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getVisitorDlg());
    }
}
