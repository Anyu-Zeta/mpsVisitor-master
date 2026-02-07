package com.tiamex.visitorTracking.view.main.admin;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.vaadin.shared.Position;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.MenuBar;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Panel;
import java.util.logging.Logger;

/*
@author cerimice
@Company Tiamex
*/

public class ChangeCompanyWin extends TemplateModalWin{
    
    private final MenuBar.MenuItem menuItem;
    
    private ComboBox<Company> company;
    
    public ChangeCompanyWin(){
        menuItem = null;
        initWin();
    }
    
    public ChangeCompanyWin(MenuBar.MenuItem value){
        menuItem = value;
        initWin();
    }
    
    private void initWin(){
        ResponsiveLayout content = new ResponsiveLayout();
            content.setWidth("100%");
        
        company = new ComboBox<>();
            Element.cfgComponent(company,ui.getLanguageUser().getProperty("changeCompanyWin.comboboxCompany"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(company);
        
        delete.setVisible(false);
        
        try{
            company.setItems(ui.getControllerCompany().getRepository().findAll());
            company.setValue(ui.getCompany());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        contentLayout.addComponent(content);
        setWidth(Element.windowWidthPercent());
        setCaption(language.getProperty("changeCompanyWin.caption"));
    }

    @Override
    protected void loadData(long id){}

    @Override
    protected void buttonDeleteEvent(){close();}

    @Override
    protected void buttonAcceptEvent(){
        Company objCompany = company.getValue();
        ui.setCompany(objCompany);
        ui.setContractType(objCompany.getContractType());
        if(menuItem != null){
            menuItem.setText(objCompany.getCompanyName());
        }
        Element.makeNotification(language.getProperty("changeCompanyWin.messageSucessful"),Notification.Type.HUMANIZED_MESSAGE,Position.TOP_CENTER).show(ui.getPage());
        ui.getFactoryView().getMainPanel().updateLogoCompany();
        ui.getFactoryView().getMainPanel().setMainContent(new Panel());
        close();
    }

    @Override
    protected void buttonCancelEvent(){
        close();
    }
}
