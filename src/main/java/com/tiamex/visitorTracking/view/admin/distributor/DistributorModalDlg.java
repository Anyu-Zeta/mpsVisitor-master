package com.tiamex.visitorTracking.view.admin.distributor;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Country;
import com.tiamex.visitorTracking.persistence.model.Distributor;
import com.tiamex.visitorTracking.persistence.model.State;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.tiamex.visitorTracking.view.utils.suggestionProvider.CountrySuggestionProvider;
import com.tiamex.visitorTracking.view.utils.suggestionProvider.StateSuggestionProvider;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextField;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteSuggestionProvider;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteTextField;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter;

/** @author cerimice **/
public final class DistributorModalDlg extends TemplateModalDlg{
    
    private AutocompleteSuggestionProvider spDistributorCountry;
    private AutocompleteSuggestionProvider spDistributorStates;
    
    private TextField distributorName;
    private TextField distributorEmail;
    private TextField distributorPhone;
    private AutocompleteTextField distributorCountry;
    private AutocompleteTextField distributorStates;
    private TextField distributorCity;
    private TextField distributorAddress;
    private TextField sellerFirstName;
    private TextField sellerLastName;
    private TextField sellerEmail;
    private TextField sellerPhone;
    private CheckBox active;
    
    public DistributorModalDlg(){
        this.initDlg();
    }
    
    public DistributorModalDlg(long id){
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        distributorName = new TextField();
            Element.cfgComponent(distributorName,language.getProperty("distributorModalDlg.textfieldDistributorName"));
            distributorName.setRequiredIndicatorVisible(true);
        distributorEmail = new TextField();
            Element.cfgComponent(distributorEmail,language.getProperty("distributorModalDlg.textfieldDistributorEmail"));
            distributorEmail.setRequiredIndicatorVisible(true);
        distributorPhone = new TextField();
            Element.cfgComponent(distributorPhone,language.getProperty("distributorModalDlg.textfieldDistributorPhone"));
            CustomStringBlockFormatter.Options options = new CustomStringBlockFormatter.Options();
                options.setBlocks(3,3,4);
                options.setDelimiters("-","-");
                options.setNumericOnly(true);
            new CustomStringBlockFormatter(options).extend(distributorPhone);
        distributorCountry = new AutocompleteTextField();
            Element.cfgComponent(distributorCountry,language.getProperty("distributorModalDlg.textfieldDistributorCountry"));
            distributorCountry.setMinChars(2);
            distributorCountry.addSelectListener(event -> {
                Country objCountry = (Country)event.getSuggestion().getData();
                List<String> statesList = new ArrayList<>();
                for(State objState:objCountry.getListStates()){statesList.add(objState.toString()+"&&"+objState.getId());}
                spDistributorStates = new StateSuggestionProvider(statesList);
                distributorStates.setSuggestionProvider(spDistributorStates);
            });
        distributorStates = new AutocompleteTextField();
            Element.cfgComponent(distributorStates,language.getProperty("distributorModalDlg.textfieldDistributorState"));
            distributorStates.setMinChars(2);
        distributorCity = new TextField();
            Element.cfgComponent(distributorCity,language.getProperty("distributorModalDlg.textfieldDistributorCity"));
        distributorAddress = new TextField();
            Element.cfgComponent(distributorAddress,language.getProperty("distributorModalDlg.textfieldDistributorAddress"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.setCaption("<h3>"+language.getProperty("distributorModalDlg.distributorInfo")+"</h3>");
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorName);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorEmail);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorPhone);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorCountry);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorStates);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorCity);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorAddress);
        
        sellerFirstName = new TextField();
            Element.cfgComponent(sellerFirstName,language.getProperty("distributorModalDlg.textfieldSellerFirstName"));
            sellerFirstName.setRequiredIndicatorVisible(true);
        sellerLastName = new TextField();
            Element.cfgComponent(sellerLastName,language.getProperty("distributorModalDlg.textfieldSellerLastName"));
            sellerLastName.setRequiredIndicatorVisible(true);
        sellerEmail = new TextField();
            Element.cfgComponent(sellerEmail,language.getProperty("distributorModalDlg.textfieldSellerEmail"));
            sellerEmail.setRequiredIndicatorVisible(true);
        sellerPhone = new TextField();
            Element.cfgComponent(sellerPhone,language.getProperty("distributorModalDlg.textfieldSellerPhone"));
            sellerPhone.setRequiredIndicatorVisible(true);
            options = new CustomStringBlockFormatter.Options();
                options.setBlocks(3,3,4);
                options.setDelimiters("-","-");
                options.setNumericOnly(true);
            new CustomStringBlockFormatter(options).extend(sellerPhone);
        ResponsiveRow row2 = content.addRow().withAlignment(Alignment.BOTTOM_CENTER);
            Element.cfgLayoutComponent(row2,true,true);
            row2.setCaption("<h3>"+language.getProperty("distributorModalDlg.sellerInfo")+"</h3>");
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerFirstName);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerLastName);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerEmail);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerPhone);
            
        active = new CheckBox();
            active.setValue(true);
        
        try{
            List<String> countryList = new ArrayList<>();
            for(Country objCountry:ui.getControllerCountry().getRepository().findAll()){
                countryList.add(objCountry.toString() + "&&" + objCountry.getId());
            }
            spDistributorCountry = new CountrySuggestionProvider(countryList, ui.getUser().getLanguage());
            distributorCountry.setSuggestionProvider(spDistributorCountry);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("distributorModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            Distributor obj = ui.getControllerDistributor().getRepository().findById(id).get();
                this.id = obj.getId();
                distributorName.setValue(obj.getDistributorName());
                distributorEmail.setValue(obj.getDistributorEmail());
                distributorPhone.setValue(obj.getDistributorPhone());
                distributorCountry.setValue(obj.getDistributorCountry());
                distributorStates.setValue(obj.getDistributorState());
                distributorCity.setValue(obj.getDistributorCity());
                distributorAddress.setValue(obj.getDistributorAddress());
                sellerFirstName.setValue(obj.getSellerFirstName());
                sellerLastName.setValue(obj.getSellerLastName());
                sellerEmail.setValue(obj.getSellerEmail());
                sellerPhone.setValue(obj.getSellerPhone());
                active.setValue(obj.isActive());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Distributor obj = new Distributor();
                obj.setId(id);
                obj.setActive(active.getValue());
                obj.setDistributorAddress(distributorAddress.getValue());
                obj.setDistributorCity(distributorCity.getValue());
                obj.setDistributorCountry(distributorCountry.getValue());
                obj.setDistributorEmail(distributorEmail.getValue());
                obj.setDistributorName(distributorName.getValue());
                obj.setDistributorPhone(distributorPhone.getValue());
                obj.setDistributorState(distributorStates.getValue());
                obj.setSellerEmail(sellerEmail.getValue());
                obj.setSellerFirstName(sellerFirstName.getValue());
                obj.setSellerLastName(sellerLastName.getValue());
                obj.setSellerPhone(sellerPhone.getValue());
            obj = ui.getControllerDistributor().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("distributorModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getDistributorDlg());
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getDistributorDlg());
    }
}
