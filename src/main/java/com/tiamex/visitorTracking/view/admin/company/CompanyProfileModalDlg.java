package com.tiamex.visitorTracking.view.admin.company;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.Country;
import com.tiamex.visitorTracking.persistence.model.Language;
import com.tiamex.visitorTracking.persistence.model.State;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalDlg;
import com.tiamex.visitorTracking.view.utils.suggestionProvider.CountrySuggestionProvider;
import com.tiamex.visitorTracking.view.utils.suggestionProvider.StateSuggestionProvider;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Panel;
import com.vaadin.ui.TextField;
import com.vaadin.ui.themes.ValoTheme;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteSuggestionProvider;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteTextField;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.vaadin.textfieldformatter.CustomStringBlockFormatter;

/** @author cerimice **/
public final class CompanyProfileModalDlg extends TemplateModalDlg{
    
    private AutocompleteSuggestionProvider spCompanyCountry;
    private AutocompleteSuggestionProvider spCompanyStates;
    
    private ComboBox<Language> companyLanguage;
    private TextField companyName;
    private TextField companyPhone;
    private long companyCountryCode;
    private AutocompleteTextField companyCountry;
    private AutocompleteTextField companyState;
    private TextField companyCity;
    private TextField companyAddress;
    private TextField companyZipCode;
    private TextField companyWebsite;
    
    private TextField contactFirstName;
    private TextField contactLastName;
    private TextField contactEmail;
    private TextField contactPhone;
    private TextField contactMovilPhone;
    private TextField contactCountry;
    private TextField contactState;
    private TextField contactCity;
    private TextField contactAdress;
    private TextField contactZipCode;
    private TextField contactNote;
    private CheckBox active;
    
    private Button companyLogo;
    
    public CompanyProfileModalDlg(){
        this.initDlg();
    }
    
    public CompanyProfileModalDlg(long id){
        this.initDlg();
        loadData(id);
    }
    
    private void initDlg(){
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        companyLogo = new Button(language.getProperty("companyProfileModalDlg.buttonCompanyLogo"));
            Element.cfgComponent(companyLogo);
            companyLogo.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            companyLogo.addClickListener(event -> {ui.addWindow(new CompanyLogoWinDlg(id));});
            companyLogo.setEnabled(ui.getUser().getObjUserGroup().isRootUser() || ui.getUser().getObjUserGroup().isAdministrator());
        ResponsiveRow rowCompanyLogo = content.addRow().withAlignment(Alignment.TOP_RIGHT);
            Element.cfgLayoutComponent(rowCompanyLogo,true,true);
            rowCompanyLogo.addColumn().withDisplayRules(12,6,4,3).withComponent(companyLogo);
        
        companyLanguage = new ComboBox<>();
            Element.cfgComponent(companyLanguage,language.getProperty("companyProfileModalDlg.comboboxCompanyLanguage"));
            companyLanguage.setRequiredIndicatorVisible(true);
        companyName = new TextField();
            Element.cfgComponent(companyName,language.getProperty("companyProfileModalDlg.textfieldCompanyName"));
            companyName.setRequiredIndicatorVisible(true);
        companyPhone = new TextField();
            Element.cfgComponent(companyPhone,language.getProperty("companyProfileModalDlg.textfieldCompanyPhone"));
            CustomStringBlockFormatter.Options options = new CustomStringBlockFormatter.Options();
                options.setBlocks(3,3,4);
                options.setDelimiters("-","-");
                options.setNumericOnly(true);
                new CustomStringBlockFormatter(options).extend(companyPhone);
        companyCountry = new AutocompleteTextField();
            Element.cfgComponent(companyCountry,language.getProperty("companyProfileModalDlg.textfieldCompanyCountry"));
            companyCountry.setMinChars(2);
            companyCountry.addSelectListener(event -> {
                Country objCountry = (Country) event.getSuggestion().getData();
                companyCountryCode = objCountry.getCode();
                List<String> statesList = new ArrayList<>();
                for (State objState : objCountry.getListStates()){statesList.add(objState.toString() + "&&" + objState.getId());}
                spCompanyStates = new StateSuggestionProvider(statesList);
                companyState.setSuggestionProvider(spCompanyStates);
            });
            companyCountry.addValueChangeListener(event -> {contactCountry.setValue(companyCountry.getValue());});
        companyState = new AutocompleteTextField();
            Element.cfgComponent(companyState,language.getProperty("companyProfileModalDlg.textfieldCompanyState"));
            companyState.setMinChars(2);
            companyState.addValueChangeListener(event -> {contactState.setValue(companyState.getValue());});
        companyCity = new TextField();
            Element.cfgComponent(companyCity,language.getProperty("companyProfileModalDlg.textfieldCompanyCity"));
            companyCity.addValueChangeListener(event -> {contactCity.setValue(companyCity.getValue());});
        companyAddress = new TextField();
            Element.cfgComponent(companyAddress,language.getProperty("companyProfileModalDlg.textfieldCompanyAddress"));
            companyAddress.addValueChangeListener(event -> {contactAdress.setValue(companyAddress.getValue());});
        companyZipCode = new TextField();
            Element.cfgComponent(companyZipCode,language.getProperty("companyProfileModalDlg.textfieldCompanyZipCode"));
            companyZipCode.addValueChangeListener(event -> {contactZipCode.setValue(companyZipCode.getValue());});
        companyWebsite = new TextField();
            Element.cfgComponent(companyWebsite,language.getProperty("companyProfileModalDlg.textfieldCompanyWebsite"));
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(row1,true,true);
            row1.setCaption("<h3>"+language.getProperty("companyProfileModalDlg.companyInfo")+"</h3>");
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyLanguage);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyName);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyPhone);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyCountry);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyState);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyCity);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyAddress);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyZipCode);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(companyWebsite);
        
        contactFirstName = new TextField();
            Element.cfgComponent(contactFirstName,language.getProperty("companyProfileModalDlg.textfieldContactFirstName"));
            contactFirstName.setRequiredIndicatorVisible(true);
        contactLastName = new TextField();
            Element.cfgComponent(contactLastName,language.getProperty("companyProfileModalDlg.textfieldContactLastName"));
            contactLastName.setRequiredIndicatorVisible(true);
        contactEmail = new TextField();
            Element.cfgComponent(contactEmail,language.getProperty("companyProfileModalDlg.textfieldContactEmail"));
            contactEmail.setRequiredIndicatorVisible(true);
        contactPhone = new TextField();
            Element.cfgComponent(contactPhone,language.getProperty("companyProfileModalDlg.textfieldContactPhone"));
        options = new CustomStringBlockFormatter.Options();
                options.setBlocks(3,3,4);
                options.setDelimiters("-","-");
                options.setNumericOnly(true);
                new CustomStringBlockFormatter(options).extend(contactPhone);
        contactMovilPhone = new TextField();
            Element.cfgComponent(contactMovilPhone,language.getProperty("companyProfileModalDlg.textfieldContactMovilPhone"));
            contactMovilPhone.setRequiredIndicatorVisible(true);
            options = new CustomStringBlockFormatter.Options();
                options.setBlocks(3,3,4);
                options.setDelimiters("-","-");
                options.setNumericOnly(true);
                new CustomStringBlockFormatter(options).extend(contactMovilPhone);
        contactCountry = new TextField();
            Element.cfgComponent(contactCountry,language.getProperty("companyProfileModalDlg.textfieldContactCountry"));
        contactState = new TextField();
            Element.cfgComponent(contactState,language.getProperty("companyProfileModalDlg.textfieldContactState"));
        contactCity = new TextField();
            Element.cfgComponent(contactCity,language.getProperty("companyProfileModalDlg.textfieldContactCity"));
        contactAdress = new TextField();
            Element.cfgComponent(contactAdress,language.getProperty("companyProfileModalDlg.textfieldContactAddress"));
        contactZipCode = new TextField();
            Element.cfgComponent(contactZipCode,language.getProperty("companyProfileModalDlg.textfieldContactZipCode"));
        contactNote = new TextField();
            Element.cfgComponent(contactNote,language.getProperty("companyProfileModalDlg.textfieldContactNote"));
        ResponsiveRow row2 = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(row2,true,true);
            row2.setCaption("<h3>"+language.getProperty("companyProfileModalDlg.contactInfo")+"</h3>");
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactFirstName);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactLastName);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactEmail);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactPhone);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactMovilPhone);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactCountry);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactState);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactCity);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactAdress);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactZipCode);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(contactNote);
        active = new CheckBox();
            active.setValue(true);
        
        try{
            companyLanguage.setItems(ui.getControllerLanguage().getRepository().findAll());
            List<String> countryList = new ArrayList<>();
            for(Country objCountry:ui.getControllerCountry().getRepository().findAll()){
                countryList.add(objCountry.toString() + "&&" + objCountry.getId());
            }
            spCompanyCountry = new CountrySuggestionProvider(countryList, ui.getUser().getLanguage());
            companyCountry.setSuggestionProvider(spCompanyCountry);
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
        
        
        this.contentLayout.addComponent(content);
        this.setCaption(language.getProperty("companyProfileModalDlg.caption"));
    }
    
    @Override
    protected void loadData(long id){
        try{
            Company obj = ui.getControllerCompany().getRepository().findById(id).get();
                this.id = obj.getId();
                companyLanguage.setValue(obj.getObjLanguages());
                companyName.setValue(obj.getCompanyName());
                companyPhone.setValue(obj.getCompanyPhone());
                companyCountry.setValue(obj.getCompanyCountry());
                companyCountryCode =obj.getCompanyCountryCode();
                companyState.setValue(obj.getCompanyState());
                companyCity.setValue(obj.getCompanyCity());
                companyAddress.setValue(obj.getCompanyAddress());
                companyZipCode.setValue(obj.getCompanyZipCode());
                companyWebsite.setValue(obj.getCompanyWebsite());
                
                contactFirstName.setValue(obj.getContactFirstName());
                contactLastName.setValue(obj.getContactLastName());
                contactEmail.setValue(obj.getContactEmail());
                contactPhone.setValue(obj.getContactPhone());
                contactMovilPhone.setValue(obj.getContactMovilPhone());
                contactCountry.setValue(obj.getContactCountry());
                contactState.setValue(obj.getContactState());
                contactCity.setValue(obj.getContactCity());
                contactAdress.setValue(obj.getContactAdress());
                contactZipCode.setValue(obj.getContactZipCode());
                contactNote.setValue(obj.getContactNote());
                active.setValue(obj.isActive());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            Company obj = new Company();
                obj.setId(id);
                obj.setCompanyLanguage(companyLanguage.getValue()==null?0:companyLanguage.getValue().getId());
                obj.setCompanyName(companyName.getValue());
                obj.setCompanyPhone(companyPhone.getValue());
                obj.setCompanyCountry(companyCountry.getValue());
                obj.setCompanyCountryCode(companyCountryCode);
                obj.setCompanyState(companyState.getValue());
                obj.setCompanyCity(companyCity.getValue());
                obj.setCompanyAddress(companyAddress.getValue());
                obj.setCompanyZipCode(companyZipCode.getValue());
                obj.setCompanyWebsite(companyWebsite.getValue());
                
                obj.setContactFirstName(contactFirstName.getValue());
                obj.setContactLastName(contactLastName.getValue());
                obj.setContactEmail(contactEmail.getValue());
                obj.setContactPhone(contactPhone.getValue());
                obj.setContactMovilPhone(contactMovilPhone.getValue());
                obj.setContactCountry(contactCountry.getValue());
                obj.setContactState(contactState.getValue());
                obj.setContactCity(contactCity.getValue());
                obj.setContactAdress(contactAdress.getValue());
                obj.setContactZipCode(contactZipCode.getValue());
                obj.setContactNote(contactNote.getValue());
                obj.setActive(active.getValue());
            obj = ui.getControllerCompany().save(obj);
            if(obj != null){
                Element.makeNotification(language.getProperty("companyProfileModalDlg.saveMessage"),Notification.Type.HUMANIZED_MESSAGE).show(ui.getPage());
                ui.getFactoryView().getMainPanel().setMainContent(new Panel());
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
            Element.makeNotification(language.getProperty(ex.getMessage()),Notification.Type.WARNING_MESSAGE).show(ui.getPage());
        }
    }
    
    @Override
    protected void buttonCancelEvent(){
        ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCompanyDlg());
    }
}
