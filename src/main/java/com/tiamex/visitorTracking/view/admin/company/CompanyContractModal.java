package com.tiamex.visitorTracking.view.admin.company;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyContract;
import com.tiamex.visitorTracking.persistence.model.ContractType;
import com.tiamex.visitorTracking.persistence.model.Country;
import com.tiamex.visitorTracking.persistence.model.Distributor;
import com.tiamex.visitorTracking.persistence.model.State;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.tiamex.visitorTracking.view.utils.components.IntegerField;
import com.tiamex.visitorTracking.view.utils.suggestionProvider.CountrySuggestionProvider;
import com.tiamex.visitorTracking.view.utils.suggestionProvider.DistributorSuggestionProvider;
import com.tiamex.visitorTracking.view.utils.suggestionProvider.StateSuggestionProvider;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.DateTimeField;
import com.vaadin.ui.Notification;
import com.vaadin.ui.TextField;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteSuggestionProvider;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteTextField;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/** @author cerimice **/
public final class CompanyContractModal extends TemplateModalWin{
    
    private AutocompleteSuggestionProvider spDistributor;
    private AutocompleteSuggestionProvider spDistributorCountry;
    private AutocompleteSuggestionProvider spDistributorState;
    
    private long idCompany;
    
    private CheckBox active;
    private ComboBox<ContractType> contractType;
    private DateTimeField contractStartDate;
    private IntegerField contractDuration;
    private DateTimeField contractEndDate;
    private IntegerField contractGracePeriod;
    private AutocompleteTextField distributorName;
    private TextField distributorEmail;
    private TextField distributorPhone;
    private AutocompleteTextField distributorCountry;
    private AutocompleteTextField distributorState;
    private TextField distributorCity;
    private TextField distributorAddress;
    private TextField sellerFirstName;
    private TextField sellerLastName;
    private TextField sellerEmail;
    private TextField sellerPhone;
    
    public CompanyContractModal(Company company){
        idCompany = company.getId();
        initDlg();
    }
    
    public CompanyContractModal(long id){
        initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        delete.setVisible(false);
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        active = new CheckBox();
            Element.cfgComponent(active);
        contractType = new ComboBox<>();
            Element.cfgComponent(contractType,language.getProperty("companyContractModal.comboboxContractType"));
        contractStartDate = new DateTimeField();
            Element.cfgComponent(contractStartDate,language.getProperty("companyContractModal.datefieldContractStartDate"));
            contractStartDate.setValue(Utils.getLocalDateTimeZoneTime(ui.getTimeZone()));
        contractDuration = new IntegerField();
            Element.cfgComponent(contractDuration,language.getProperty("companyContractModal.datefieldContractDurationContract"));
            contractDuration.addValueChangeListener(event -> {contractEndDate.setValue(contractStartDate.getValue().plusMonths(contractDuration.getLongValue()));});
        contractEndDate = new DateTimeField();
            Element.cfgComponent(contractEndDate,language.getProperty("companyContractModal.datefieldContractEndDate"));
            contractEndDate.setEnabled(false);
        contractGracePeriod = new IntegerField();
            Element.cfgComponent(contractGracePeriod,language.getProperty("companyContractModal.integerfieldContractGracePeriod"));
        ResponsiveRow contractInfo = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(contractInfo,true,true);
            contractInfo.setCaption("<h3>"+language.getProperty("companyContractModal.contractInfo")+"</h3>");
            contractInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(contractType);
            contractInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(contractStartDate);
            contractInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(contractDuration);
            contractInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(contractEndDate);
            contractInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(contractGracePeriod);
            
        distributorName = new AutocompleteTextField();
            Element.cfgComponent(distributorName,language.getProperty("companyContractModal.textfieldDistributorName"));
            distributorName.setMinChars(2);
            distributorName.addSelectListener(event -> {
                Distributor objDistributor = (Distributor) event.getSuggestion().getData();
                distributorEmail.setValue(objDistributor.getDistributorEmail());
                distributorPhone.setValue(objDistributor.getDistributorPhone());
                distributorCountry.setValue(objDistributor.getDistributorCountry());
                distributorState.setValue(objDistributor.getDistributorState());
                distributorCity.setValue(objDistributor.getDistributorCity());
                distributorAddress.setValue(objDistributor.getDistributorAddress());
                sellerFirstName.setValue(objDistributor.getSellerFirstName());
                sellerLastName.setValue(objDistributor.getSellerLastName());
                sellerEmail.setValue(objDistributor.getSellerEmail());
                sellerPhone.setValue(objDistributor.getSellerPhone());
            });
        distributorEmail = new TextField();
            Element.cfgComponent(distributorEmail,language.getProperty("companyContractModal.textfieldDistributorEmail"));
        distributorPhone = new TextField();
            Element.cfgComponent(distributorPhone,language.getProperty("companyContractModal.textfieldDistributorPhone"));
        distributorCountry = new AutocompleteTextField();
            Element.cfgComponent(distributorCountry,language.getProperty("companyContractModal.textfieldDistributorCountry"));
            distributorCountry.setMinChars(2);
            distributorCountry.addSelectListener(event -> {
                Country objCountry = (Country) event.getSuggestion().getData();
                List<String> statesList = new ArrayList<>();
                for(State objState : objCountry.getListStates()){statesList.add(objState.toString() + "&&" + objState.getId());}
                spDistributorState = new StateSuggestionProvider(statesList);
                distributorState.setSuggestionProvider(spDistributorState);
            });
        distributorState = new AutocompleteTextField();
            Element.cfgComponent(distributorState,language.getProperty("companyContractModal.textfieldDistributorState"));
        distributorCity = new TextField();
            Element.cfgComponent(distributorCity,language.getProperty("companyContractModal.textfieldDistributorCity"));
        distributorAddress = new TextField();
            Element.cfgComponent(distributorAddress,language.getProperty("companyContractModal.textfieldDistributorAddress"));
        ResponsiveRow distributorInfo = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(distributorInfo,true,true);
            distributorInfo.setCaption("<h3>"+language.getProperty("companyContractModal.distributorInfo")+"</h3>");
            distributorInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorName);
            distributorInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorEmail);
            distributorInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorPhone);
            distributorInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorCountry);
            distributorInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorState);
            distributorInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorCity);
            distributorInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(distributorAddress);
            
        sellerFirstName = new TextField();
            Element.cfgComponent(sellerFirstName,language.getProperty("companyContractModal.textfieldSellerFirstName"));
        sellerLastName = new TextField();
            Element.cfgComponent(sellerLastName,language.getProperty("companyContractModal.textfieldSellerLastName"));
        sellerEmail = new TextField();
            Element.cfgComponent(sellerEmail,language.getProperty("companyContractModal.textfieldSellerEmail"));
        sellerPhone = new TextField();
            Element.cfgComponent(sellerPhone,language.getProperty("companyContractModal.textfieldSellerPhone"));
        ResponsiveRow sellerInfo = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(sellerInfo,true,true);
            sellerInfo.setCaption("<h3>"+language.getProperty("companyContractModal.sellerInfo")+"</h3>");
            sellerInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerFirstName);
            sellerInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerLastName);
            sellerInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerEmail);
            sellerInfo.addColumn().withDisplayRules(12,12,12,12).withComponent(sellerPhone);

        try{
            contractType.setItems(ui.getControllerContractType().getRepository().findAll());
            
            List<String> distributorList = new ArrayList<>();
            for(Distributor objDistributor:ui.getControllerDistributor().getRepository().findAll()){
                distributorList.add(objDistributor.toString() + "&&" + objDistributor.getId());
            }
            spDistributor = new DistributorSuggestionProvider(distributorList);
            distributorName.setSuggestionProvider(spDistributor);
            
            List<String> countryList = new ArrayList<>();
            for(Country objCountry:ui.getControllerCountry().getRepository().findAll()){
                countryList.add(objCountry.toString() + "&&" + objCountry.getId());
            }
            spDistributorCountry = new CountrySuggestionProvider(countryList,ui.getUser().getLanguage());
            distributorCountry.setSuggestionProvider(spDistributorCountry);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        this.contentLayout.addComponent(content);
        setHeight("60%");
        setCaption(language.getProperty("companyContractModal.caption"));
        contractDuration.setValue(6);
    }
    
    @Override
    protected void loadData(long id){
        try{
            CompanyContract obj = ui.getControllerCompanyContract().getRepository().getOne(id);
                this.id = obj.getId();
                idCompany = obj.getCompany();
                active.setValue(obj.isActive());
                contractType.setValue(obj.getObjContractType());
                contractStartDate.setValue(Utils.getLocalDateTimeUniversalZone(obj.getContractStartDate(),Utils.UNIVERSAL,ui.getTimeZone()));
                contractEndDate.setValue(Utils.getLocalDateTimeUniversalZone(obj.getContractEndDate(),Utils.UNIVERSAL,ui.getTimeZone()));
                contractGracePeriod.setValue(obj.getContractGracePeriod());
                distributorName.setValue(obj.getDistributorName());
                distributorEmail.setValue(obj.getDistributorEmail());
                distributorPhone.setValue(obj.getDistributorPhone());
                distributorCountry.setValue(obj.getDistributorCountry());
                distributorState.setValue(obj.getDistributorState());
                distributorCity.setValue(obj.getDistributorCity());
                distributorAddress.setValue(obj.getDistributorAddress());
                sellerFirstName.setValue(obj.getSellerFirstName());
                sellerLastName.setValue(obj.getSellerLastName());
                sellerEmail.setValue(obj.getSellerEmail());
                sellerPhone.setValue(obj.getSellerPhone());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void buttonAcceptEvent(){
        try{
            CompanyContract obj = new CompanyContract();
                obj.setId(this.id);
                obj.setCompany(idCompany);
                obj.setActive(active.getValue());
                obj.setContractType(contractType.getValue()==null?0:contractType.getValue().getId());
                obj.setContractStartDate(Utils.getLocalDateTimeUniversalZone(contractStartDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL));
                obj.setContractEndDate(Utils.getLocalDateTimeUniversalZone(contractEndDate.getValue(),ui.getTimeZone(),Utils.UNIVERSAL));
                obj.setContractGracePeriod(contractGracePeriod.getLongValue());
                obj.setDistributorName(distributorName.getValue());
                obj.setDistributorEmail(distributorEmail.getValue());
                obj.setDistributorPhone(distributorPhone.getValue());
                obj.setDistributorCountry(distributorCountry.getValue());
                obj.setDistributorState(distributorState.getValue());
                obj.setDistributorCity(distributorCity.getValue());
                obj.setDistributorAddress(distributorAddress.getValue());
                obj.setSellerFirstName(sellerFirstName.getValue());
                obj.setSellerLastName(sellerLastName.getValue());
                obj.setSellerEmail(sellerEmail.getValue());
                obj.setSellerPhone(sellerPhone.getValue());
            obj = ui.getControllerCompanyContract().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("companyContractModal.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCompanyDlg());
                close();
                ui.addWindow(new CompanyContractWin(idCompany));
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
