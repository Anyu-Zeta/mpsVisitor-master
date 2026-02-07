package com.tiamex.visitorTracking.view.main.host;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.view.admin.host.HostModalDlg;
import com.tiamex.visitorTracking.view.admin.user.ShowEulaDlg;
import com.tiamex.visitorTracking.view.main.ShowLegalDlg;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.tiamex.visitorTracking.view.widget.ResourcesHostWidgetDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.ThemeResource;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Image;
import com.vaadin.ui.Label;
import com.vaadin.ui.MenuBar;
import com.vaadin.ui.Panel;
import com.vaadin.ui.VerticalLayout;
import com.vaadin.ui.themes.ValoTheme;
import java.util.Properties;

/**
@author fenriv
@company Tiamex
**/

public class MainPanelHost extends Panel{
    
    private VisitorTrackingUI ui;
    private Properties language;
    
    private VerticalLayout bodyContentLayout;
    private ResponsiveLayout footerLayout;
    
    private Image logoCompany;
    public void updateLogoCompany(){
        Element.loadImage(logoCompany,ui.getBaseDir()+"/company/logo/logoCompany"+ui.getCompany().getId()+".png","images/logo/logoH50.png");
    }
    
    private Image logoHostProfile;
    public void updateLogoUserProfile(){
        Element.loadImage(logoHostProfile,ui.getBaseDir()+"/host/hostImage"+ui.getHost().getId()+".png","images/icons/user.png");
    }
    
    public MainPanelHost(){
        initDlg();
    }

    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        
        /** Header layout **/
        logoCompany = new Image(null,new ThemeResource("images/logo/logoH50.png"));
            logoCompany.setHeight("60px");
            logoCompany.setResponsive(true);
            updateLogoCompany();
        
        Image logoRtdiq = new Image(null,new ThemeResource("images/logo/logoH50.png"));
            logoRtdiq.setHeight("60px");
            logoRtdiq.setResponsive(true);
        
        logoHostProfile = new Image(null,new ThemeResource("images/icons/user.png"));
                logoHostProfile.setHeight("60px");
                logoHostProfile.setResponsive(true);
                updateLogoUserProfile();

        MenuBar userMenu = makeMenu();
            userMenu.addStyleName(ValoTheme.COMBOBOX_BORDERLESS);
            userMenu.addStyleName(ValoTheme.COMBOBOX_TINY);
        VerticalLayout userLogoLayout = new VerticalLayout();
            Element.cfgLayoutComponent(userLogoLayout,false,false);
            userLogoLayout.addComponent(logoHostProfile);
            userLogoLayout.addComponent(userMenu);
            userLogoLayout.setComponentAlignment(logoHostProfile,Alignment.TOP_CENTER);
            userLogoLayout.setComponentAlignment(userMenu,Alignment.TOP_CENTER);
        
        /** Header Layout **/
        ResponsiveLayout headerLayout = new ResponsiveLayout();
            headerLayout.addStyleName(ExtrasCSS.CARD);
            ResponsiveRow row = headerLayout.addRow().withAlignment(Alignment.MIDDLE_CENTER);
                row.setSpacing(ResponsiveRow.SpacingSize.SMALL,true);
                row.addColumn().withDisplayRules(12,4,3,2).withComponent(logoCompany).addStyleName(ExtrasCSS.CENTER_CONTENT);
                row.addColumn().withDisplayRules(12,6,6,8).withComponent(logoRtdiq).addStyleName(ExtrasCSS.CENTER_CONTENT);
                row.addColumn().withDisplayRules(12,2,3,2).withComponent(userLogoLayout).addStyleName(ExtrasCSS.CENTER_CONTENT);
        
        /** Left Layout -> Quick Tools **/
        ResourcesHostWidgetDlg objResourcesHostWidgetDlg = new ResourcesHostWidgetDlg();
        ResponsiveLayout lefLayout = new ResponsiveLayout();
            Element.cfgLayoutComponent(lefLayout);
            ResponsiveRow leftLayoutRow1 = lefLayout.addRow().withAlignment(Alignment.TOP_CENTER);
                Element.cfgLayoutComponent(leftLayoutRow1,true,false);
                leftLayoutRow1.addColumn().withDisplayRules(12,12,12,12).withComponent(objResourcesHostWidgetDlg);
        
        /** Main content **/
        bodyContentLayout = new VerticalLayout();
            Element.cfgLayoutComponent(bodyContentLayout,false,false);
            bodyContentLayout.setSizeFull();
        
        ResponsiveLayout contentLayout = new ResponsiveLayout();
            contentLayout.setSizeFull();
            ResponsiveRow contentRow = contentLayout.addRow();
                Element.cfgLayoutComponent(contentRow,true,false);
                contentRow.addColumn().withDisplayRules(12,2,2,2).withComponent(lefLayout);
                contentRow.addColumn().withDisplayRules(12,10,10,10).withComponent(bodyContentLayout);
        
        Label labelCopyright = new Label(language.getProperty("mainHostPanel.labelCopyright"));
            Element.cfgComponent(labelCopyright);
        Button buttonPrivacyPolic = new Button(language.getProperty("mainHostPanel.buttonPrivacyPolic"));
            Element.cfgComponent(buttonPrivacyPolic);
            buttonPrivacyPolic.addStyleName(ValoTheme.BUTTON_BORDERLESS);
            buttonPrivacyPolic.addClickListener(event -> {ui.addWindow(new ShowLegalDlg("privacyPolicy.leg",ui.getLanguageUser()));});
        Button buttonEULA = new Button(language.getProperty("mainHostPanel.buttonEULA"));
            Element.cfgComponent(buttonEULA);
            buttonEULA.addStyleName(ValoTheme.BUTTON_BORDERLESS);
            buttonEULA.addClickListener(event -> {ui.addWindow(new ShowEulaDlg(false));});
        footerLayout = new ResponsiveLayout();
            Element.cfgLayoutComponent(footerLayout);
            ResponsiveRow footerLayoutRow = footerLayout.addRow().withAlignment(Alignment.MIDDLE_CENTER);
                footerLayoutRow.addColumn().withDisplayRules(12,12,4,3).withComponent(labelCopyright);
                footerLayoutRow.addColumn().withDisplayRules(12,12,3,2).withComponent(buttonPrivacyPolic);
                footerLayoutRow.addColumn().withDisplayRules(12,12,3,2).withComponent(buttonEULA);
        
        /** Content layout **/
        VerticalLayout mainLayout = new VerticalLayout();
            Element.cfgLayoutComponent(mainLayout,true,true);
            mainLayout.addComponent(headerLayout);
            mainLayout.addComponent(contentLayout);
            mainLayout.addComponent(footerLayout);
            mainLayout.setComponentAlignment(headerLayout,Alignment.TOP_CENTER);
            mainLayout.setComponentAlignment(contentLayout,Alignment.TOP_CENTER);
            mainLayout.setComponentAlignment(footerLayout,Alignment.TOP_CENTER);
        
        /** set configuration **/
        this.setContent(mainLayout);
        this.setSizeFull();
        
        Panel objPanel = new Panel();
            objPanel.setWidth("100%");
            objPanel.setHeight(Element.windowHeightPx(70)+"px");
        setMainContent(objPanel);
    }
    
    public void setMainContent(Panel panel){
        bodyContentLayout.removeAllComponents();
        bodyContentLayout.addComponent(panel);
    }

    private void logoutEvent(){
        this.getUI().getSession().close();
        this.getUI().getPage().reload();
    }
    
    private MenuBar makeMenu(){
        MenuBar mainMenu = new MenuBar();
            /** Menu Usuario **/
            MenuBar.MenuItem menuHost = mainMenu.addItem(ui.getHost().getName(),null,null);
                MenuBar.MenuItem hostProfile = menuHost.addItem(language.getProperty("mainHostPanel.menuHostProfile"),VaadinIcons.USER_CARD,(MenuBar.MenuItem selectedItem) -> {setMainContent(new HostModalDlg(ui.getHost().getId()));});
                menuHost.addSeparator();
                MenuBar.MenuItem hostVersion = menuHost.addItem(language.getProperty("mainHostPanel.menuHostVersion")+": "+ui.getVersion(),VaadinIcons.CLOCK,null);
                MenuBar.MenuItem hostLogout = menuHost.addItem(language.getProperty("mainHostPanel.menuHostLogout"),VaadinIcons.EXIT_O,(MenuBar.MenuItem selectedItem) -> {logoutEvent();});
        return mainMenu;
    }
}