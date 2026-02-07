package com.tiamex.visitorTracking.view.admin;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextField;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CompanyCustomfieldModalDlg extends TemplateModalDlg{
    
    private CheckBox activeUseBadges;
    
    private CheckBox activeCustomfield01;
    private CheckBox activeCustomfield02;
    private CheckBox activeCustomfield03;
    private CheckBox activeCustomfield04;
    private CheckBox activeCustomfield05;
    private CheckBox activeCustomfield06;
    private CheckBox activeCustomfield07;
    private CheckBox activeCustomfield08;
    private CheckBox activeCustomfield09;
    private CheckBox activeCustomfield10;
    
    private CheckBox requiredCustomfield01;
    private CheckBox requiredCustomfield02;
    private CheckBox requiredCustomfield03;
    private CheckBox requiredCustomfield04;
    private CheckBox requiredCustomfield05;
    private CheckBox requiredCustomfield06;
    private CheckBox requiredCustomfield07;
    private CheckBox requiredCustomfield08;
    private CheckBox requiredCustomfield09;
    private CheckBox requiredCustomfield10;
    
    private TextField namedCustomfield01;
    private TextField namedCustomfield02;
    private TextField namedCustomfield03;
    private TextField namedCustomfield04;
    private TextField namedCustomfield05;
    private TextField namedCustomfield06;
    private TextField namedCustomfield07;
    private TextField namedCustomfield08;
    private TextField namedCustomfield09;
    private TextField namedCustomfield10;
    
    public CompanyCustomfieldModalDlg(Company company){
        initDlg();
        loadData(company.getListCompanyCustomfieldAccessLogs().get(0).getId());
    }
    
    private void initDlg(){
        
        activeUseBadges = new CheckBox();
            Element.cfgComponent(activeUseBadges,language.getProperty("companyCustomfieldModalDlg.checkboxActiveUseBadges"));
        
        activeCustomfield01 = createCheckBoxActive();
        activeCustomfield02 = createCheckBoxActive();
        activeCustomfield03 = createCheckBoxActive();
        activeCustomfield04 = createCheckBoxActive();
        activeCustomfield05 = createCheckBoxActive();
        activeCustomfield06 = createCheckBoxActive();
        activeCustomfield07 = createCheckBoxActive();
        activeCustomfield08 = createCheckBoxActive();
        activeCustomfield09 = createCheckBoxActive();
        activeCustomfield10 = createCheckBoxActive();
        
        requiredCustomfield01 = createCheckBoxRequired();
        requiredCustomfield02 = createCheckBoxRequired();
        requiredCustomfield03 = createCheckBoxRequired();
        requiredCustomfield04 = createCheckBoxRequired();
        requiredCustomfield05 = createCheckBoxRequired();
        requiredCustomfield06 = createCheckBoxRequired();
        requiredCustomfield07 = createCheckBoxRequired();
        requiredCustomfield08 = createCheckBoxRequired();
        requiredCustomfield09 = createCheckBoxRequired();
        requiredCustomfield10 = createCheckBoxRequired();
        
        namedCustomfield01 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield01");
        namedCustomfield02 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield02");
        namedCustomfield03 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield03");
        namedCustomfield04 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield04");
        namedCustomfield05 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield05");
        namedCustomfield06 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield06");
        namedCustomfield07 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield07");
        namedCustomfield08 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield08");
        namedCustomfield09 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield09");
        namedCustomfield10 = createTextField("companyCustomfieldModalDlg.textfieldNameCustomfield10");
        
        activeCustomfield01.addValueChangeListener(event -> {eventCheckBox(activeCustomfield01, requiredCustomfield01, namedCustomfield01);});
        activeCustomfield02.addValueChangeListener(event -> {eventCheckBox(activeCustomfield02, requiredCustomfield02, namedCustomfield02);});
        activeCustomfield03.addValueChangeListener(event -> {eventCheckBox(activeCustomfield03, requiredCustomfield03, namedCustomfield03);});
        activeCustomfield04.addValueChangeListener(event -> {eventCheckBox(activeCustomfield04, requiredCustomfield04, namedCustomfield04);});
        activeCustomfield05.addValueChangeListener(event -> {eventCheckBox(activeCustomfield05, requiredCustomfield05, namedCustomfield05);});
        activeCustomfield06.addValueChangeListener(event -> {eventCheckBox(activeCustomfield06, requiredCustomfield06, namedCustomfield06);});
        activeCustomfield07.addValueChangeListener(event -> {eventCheckBox(activeCustomfield07, requiredCustomfield07, namedCustomfield07);});
        activeCustomfield08.addValueChangeListener(event -> {eventCheckBox(activeCustomfield08, requiredCustomfield08, namedCustomfield08);});
        activeCustomfield09.addValueChangeListener(event -> {eventCheckBox(activeCustomfield09, requiredCustomfield09, namedCustomfield09);});
        activeCustomfield10.addValueChangeListener(event -> {eventCheckBox(activeCustomfield10, requiredCustomfield10, namedCustomfield10);});
        
        activeCustomfield01.setValue(false);
        activeCustomfield02.setValue(false);
        activeCustomfield03.setValue(false);
        activeCustomfield04.setValue(false);
        activeCustomfield05.setValue(false);
        activeCustomfield06.setValue(false);
        activeCustomfield07.setValue(false);
        activeCustomfield08.setValue(false);
        activeCustomfield09.setValue(false);
        activeCustomfield10.setValue(false);
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
            ResponsiveRow rowContent = content.addRow().withAlignment(Alignment.BOTTOM_RIGHT);
                Element.cfgLayoutComponent(rowContent,true,false);
                rowContent.addColumn().withDisplayRules(12,12,12,12).withComponent(activeUseBadges);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield01); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield01); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield01);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield02); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield02); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield02);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield03); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield03); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield03);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield04); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield04); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield04);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield05); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield05); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield05);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield06); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield06); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield06);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield07); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield07); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield07);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield08); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield08); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield08);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield09); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield09); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield09);
                rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(activeCustomfield10); rowContent.addColumn().withDisplayRules(2,2,2,2).withComponent(requiredCustomfield10); rowContent.addColumn().withDisplayRules(8,8,8,8).withComponent(namedCustomfield10);
        
        contentLayout.addComponent(content);
        setCaption(language.getProperty("companyCustomfieldModalDlg.caption"));
        
    }
    
    private void eventCheckBox(CheckBox active,CheckBox required,TextField name){
        required.setEnabled(active.getValue());
        name.setEnabled(active.getValue());
        name.setEnabled(active.getValue());
    }
    
    private CheckBox createCheckBoxActive(){
        CheckBox checkBox = new CheckBox();
            Element.cfgComponent(checkBox,language.getProperty("companyCustomfieldModalDlg.checkboxActive"));
        return checkBox;
    }
    
    private CheckBox createCheckBoxRequired(){
        CheckBox checkBox = new CheckBox();
            Element.cfgComponent(checkBox,language.getProperty("companyCustomfieldModalDlg.checkboxRequired"));
            checkBox.setEnabled(false);
        return checkBox;
    }
    
    private TextField createTextField(String caption){
        TextField textField = new TextField();
            Element.cfgComponent(textField,language.getProperty(caption));
            textField.setEnabled(false);
        return textField;
    }
    
    @Override
    protected void loadData(long id){
        try{
            CompanyCustomfield obj = ui.getControllerCompanyCustomfield().getRepository().findById(id).get();
            this.id = obj.getId();
            activeUseBadges.setValue(obj.isActiveUseBadges());
            activeCustomfield01.setValue(obj.isActiveCustomfield01());
            activeCustomfield02.setValue(obj.isActiveCustomfield02());
            activeCustomfield03.setValue(obj.isActiveCustomfield03());
            activeCustomfield04.setValue(obj.isActiveCustomfield04());
            activeCustomfield05.setValue(obj.isActiveCustomfield05());
            activeCustomfield06.setValue(obj.isActiveCustomfield06());
            activeCustomfield07.setValue(obj.isActiveCustomfield07());
            activeCustomfield08.setValue(obj.isActiveCustomfield08());
            activeCustomfield09.setValue(obj.isActiveCustomfield09());
            activeCustomfield10.setValue(obj.isActiveCustomfield10());
            
            requiredCustomfield01.setValue(obj.isRequieredCustomfield01());
            requiredCustomfield02.setValue(obj.isRequieredCustomfield02());
            requiredCustomfield03.setValue(obj.isRequieredCustomfield03());
            requiredCustomfield04.setValue(obj.isRequieredCustomfield04());
            requiredCustomfield05.setValue(obj.isRequieredCustomfield05());
            requiredCustomfield06.setValue(obj.isRequieredCustomfield06());
            requiredCustomfield07.setValue(obj.isRequieredCustomfield07());
            requiredCustomfield08.setValue(obj.isRequieredCustomfield08());
            requiredCustomfield09.setValue(obj.isRequieredCustomfield09());
            requiredCustomfield10.setValue(obj.isRequieredCustomfield10());
            
            namedCustomfield01.setValue(obj.getNameCustomfield01());
            namedCustomfield02.setValue(obj.getNameCustomfield02());
            namedCustomfield03.setValue(obj.getNameCustomfield03());
            namedCustomfield04.setValue(obj.getNameCustomfield04());
            namedCustomfield05.setValue(obj.getNameCustomfield05());
            namedCustomfield06.setValue(obj.getNameCustomfield06());
            namedCustomfield07.setValue(obj.getNameCustomfield07());
            namedCustomfield08.setValue(obj.getNameCustomfield08());
            namedCustomfield09.setValue(obj.getNameCustomfield09());
            namedCustomfield10.setValue(obj.getNameCustomfield10());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            CompanyCustomfield obj = new CompanyCustomfield();
                obj.setId(id);
                obj.setCompany(ui.getCompany().getId());
                obj.setActiveUseBadges(activeUseBadges.getValue());
                obj.setActiveCustomfield01(activeCustomfield01.getValue());
                obj.setActiveCustomfield02(activeCustomfield02.getValue());
                obj.setActiveCustomfield03(activeCustomfield03.getValue());
                obj.setActiveCustomfield04(activeCustomfield04.getValue());
                obj.setActiveCustomfield05(activeCustomfield05.getValue());
                obj.setActiveCustomfield06(activeCustomfield06.getValue());
                obj.setActiveCustomfield07(activeCustomfield07.getValue());
                obj.setActiveCustomfield08(activeCustomfield08.getValue());
                obj.setActiveCustomfield09(activeCustomfield09.getValue());
                obj.setActiveCustomfield10(activeCustomfield10.getValue());
                obj.setRequieredCustomfield01(requiredCustomfield01.getValue());
                obj.setRequieredCustomfield02(requiredCustomfield02.getValue());
                obj.setRequieredCustomfield03(requiredCustomfield03.getValue());
                obj.setRequieredCustomfield04(requiredCustomfield04.getValue());
                obj.setRequieredCustomfield05(requiredCustomfield05.getValue());
                obj.setRequieredCustomfield06(requiredCustomfield06.getValue());
                obj.setRequieredCustomfield07(requiredCustomfield07.getValue());
                obj.setRequieredCustomfield08(requiredCustomfield08.getValue());
                obj.setRequieredCustomfield09(requiredCustomfield09.getValue());
                obj.setRequieredCustomfield10(requiredCustomfield10.getValue());
                obj.setNameCustomfield01(namedCustomfield01.getValue());
                obj.setNameCustomfield02(namedCustomfield02.getValue());
                obj.setNameCustomfield03(namedCustomfield03.getValue());
                obj.setNameCustomfield04(namedCustomfield04.getValue());
                obj.setNameCustomfield05(namedCustomfield05.getValue());
                obj.setNameCustomfield06(namedCustomfield06.getValue());
                obj.setNameCustomfield07(namedCustomfield07.getValue());
                obj.setNameCustomfield08(namedCustomfield08.getValue());
                obj.setNameCustomfield09(namedCustomfield09.getValue());
                obj.setNameCustomfield10(namedCustomfield10.getValue());
            obj = ui.getControllerCompanyCustomfield().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("companyCustomfieldModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getAdminDlg());
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getAdminDlg());
    }
}
