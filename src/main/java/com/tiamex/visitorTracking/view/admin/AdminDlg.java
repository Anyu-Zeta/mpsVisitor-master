package com.tiamex.visitorTracking.view.admin;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.view.utils.CardButton;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.vaadin.event.LayoutEvents;
import com.vaadin.shared.ui.ContentMode;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Label;
import com.vaadin.ui.Panel;
import com.vaadin.ui.VerticalLayout;
import java.util.Properties;

/**
 *
 * @author fenriv
 */
public class AdminDlg extends Panel{
    
    private VisitorTrackingUI ui;
    private Properties language;
    private VerticalLayout mainLayout;
    
    public AdminDlg(){
        initC();
    }

    private void initC(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        
        mainLayout = new VerticalLayout();

        // Catalogs Section
        Label dataLabel = new Label("<b>"+language.getProperty("adminDlg.dataTitle")+"</b> <hr>",ContentMode.HTML);
            dataLabel.setWidth("100%");
        CardButton company = new CardButton("images/icons/admin/company.png",language.getProperty("adminDlg.cardButtonCompany"));
            company.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCompanyDlg());});
        CardButton distributor = new CardButton("images/icons/admin/distributor.png",language.getProperty("adminDlg.cardButtonDistributor"));
            distributor.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getDistributorDlg());});
        CardButton visitors = new CardButton("images/icons/admin/visitor.png",language.getProperty("adminDlg.cardButtonVisitor"));
            visitors.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getVisitorDlg());});
        CardButton hostsLocations = new CardButton("images/icons/admin/location.png",language.getProperty("adminDlg.cardButtonLocation"));
            hostsLocations.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getLocationDlg());});
        CardButton checkPoint = new CardButton("images/icons/admin/checkPoint.png",language.getProperty("adminDlg.cardButtonCheckPoint"));
            checkPoint.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getCheckPointDlg());});
        CardButton hosts = new CardButton("images/icons/admin/host.png",language.getProperty("adminDlg.cardButtonHost"));
            hosts.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getHostDlg());});
        CardButton devices = new CardButton("images/icons/admin/device.png",language.getProperty("adminDlg.cardButtonDevice"));
            devices.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getDeviceDlg());});
        CardButton blackList = new CardButton("images/icons/admin/blackList.png",language.getProperty("adminDlg.cardButtonBlackList"));
            blackList.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getBlackListDlg());});
        CardButton badges = new CardButton("images/icons/admin/badge.png",language.getProperty("adminDlg.cardButtonBadge"));
            badges.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getBadgeDlg());});
        CardButton users = new CardButton("images/icons/admin/users.png",language.getProperty("adminDlg.cardButtonUsers"));
            users.addLayoutClickListener((LayoutEvents.LayoutClickEvent event) -> {ui.getFactoryView().getMainPanel().setMainContent(ui.getFactoryView().getUserDlg());});
        ResponsiveLayout layoutCatalogs = new ResponsiveLayout();
            layoutCatalogs.setWidth("100%");
            ResponsiveRow rowData = layoutCatalogs.addRow().withAlignment(Alignment.TOP_LEFT);
                Element.cfgLayoutComponent(rowData,true,true);
                rowData.addColumn().withDisplayRules(12,12,12,12).withComponent(dataLabel);
                if(ui.getUser().getObjUserGroup().isRootUser()){rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(company);}
                if(ui.getUser().getObjUserGroup().isRootUser()){rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(distributor);}
                rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(visitors);
                rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(hostsLocations);
                rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(checkPoint);
                rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(hosts);
                rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(devices);
                if(ui.getUser().getObjUserGroup().isRootUser() || ui.getUser().getObjUserGroup().isAdministrator()){rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(blackList);}
                rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(badges);
                rowData.addColumn().withDisplayRules(6,4,3,3).withComponent(users);
        
        // Settings Section
        Label settingsLabel = new Label("<b>"+language.getProperty("adminDlg.settingsTitle")+"</b><hr>",ContentMode.HTML);
            settingsLabel.setWidth("100%");
        CardButton visitorCustomFields = new CardButton("images/icons/admin/visitorCustomFields.png",language.getProperty("adminDlg.cardButtonVisitorCustomFields"));
            visitorCustomFields.addLayoutClickListener((LayoutEvents.LayoutClickEvent event)-> {ui.getFactoryView().getMainPanel().setMainContent(new CompanyCustomfieldVisitorModalDlg(ui.getCompany()));});
        CardButton accessLogCustomFields = new CardButton("images/icons/admin/accessLogCustomFields.png",language.getProperty("adminDlg.cardButtonAccessLogCustomFields"));
            accessLogCustomFields.addLayoutClickListener((LayoutEvents.LayoutClickEvent event)-> {ui.getFactoryView().getMainPanel().setMainContent(new CompanyCustomfieldModalDlg(ui.getCompany()));});
        ResponsiveLayout layoutSettings = new ResponsiveLayout();
            layoutSettings.setWidth("100%");
            ResponsiveRow rowSettings = layoutSettings.addRow().withAlignment(Alignment.TOP_LEFT);
                Element.cfgLayoutComponent(rowSettings,true,true);
                rowSettings.addColumn().withDisplayRules(12,12,12,12).withComponent(settingsLabel);
                if(ui.getUser().getObjUserGroup().isRootUser() || ui.getUser().getObjUserGroup().isDealer()|| ui.getUser().getObjUserGroup().isAdministrator()){rowSettings.addColumn().withDisplayRules(6,4,3,3).withComponent(visitorCustomFields);}
                if(ui.getUser().getObjUserGroup().isRootUser() || ui.getUser().getObjUserGroup().isDealer()|| ui.getUser().getObjUserGroup().isAdministrator()){rowSettings.addColumn().withDisplayRules(6,4,3,3).withComponent(accessLogCustomFields);}
               
        // Templates Section
        Label ttemplateLabel = new Label("<b>"+language.getProperty("adminDlg.templatesTitle")+"</b> <hr>",ContentMode.HTML);
            ttemplateLabel.setWidth("100%");
        CardButton mail = new CardButton("images/icons/admin/mail.png",language.getProperty("adminDlg.cardButtonMails"));
            mail.addLayoutClickListener((LayoutEvents.LayoutClickEvent event)-> {ui.getFactoryView().getMainPanel().setMainContent(new CompanyMailingModalDlg(ui.getCompany()));});
        CardButton sms = new CardButton("images/icons/admin/sms.png",language.getProperty("adminDlg.cardButtonSms"));
            sms.addLayoutClickListener((LayoutEvents.LayoutClickEvent event)-> {ui.getFactoryView().getMainPanel().setMainContent(new CompanyMessageSmsModalDlg(ui.getCompany()));});
        ResponsiveLayout layoutTemplates = new ResponsiveLayout();
            layoutTemplates.setWidth("100%");
            ResponsiveRow rowTemplates = layoutTemplates.addRow().withAlignment(Alignment.TOP_LEFT);
                Element.cfgLayoutComponent(rowTemplates,true,true);
                rowTemplates.addColumn().withDisplayRules(12,12,12,12).withComponent(ttemplateLabel);
                rowTemplates.addColumn().withDisplayRules(6,4,3,3).withComponent(mail);
                rowTemplates.addColumn().withDisplayRules(6,4,3,3).withComponent(sms);
        
        mainLayout.addComponent(layoutCatalogs);
        mainLayout.addComponent(layoutSettings);
        if(ui.getUser().getObjUserGroup().isRootUser()){mainLayout.addComponent(layoutTemplates);}
        
        this.setContent(mainLayout);
        this.setHeight("450px");
        this.addStyleName(ExtrasCSS.PANEL_FRIENDLY);
        this.setCaption(language.getProperty("adminDlg.caption"));
        this.setHeight(Element.windowHeightPx());
    }
    
}
