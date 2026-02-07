package com.tiamex.visitorTracking.view.admin.company;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.CompanyContract;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.shared.ui.grid.ColumnResizeMode;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Grid;
import com.vaadin.ui.VerticalLayout;
import com.vaadin.ui.Window;
import com.vaadin.ui.renderers.DateRenderer;
import com.vaadin.ui.themes.ValoTheme;
import java.text.SimpleDateFormat;
import java.util.Properties;
import java.util.logging.Logger;

/** @author cerimice **/
public class CompanyContractWin extends Window{
    
    private VisitorTrackingUI ui;
    private Properties language;
    
    private long idCompany;
    
    private Button add;
    
    private Grid<CompanyContract> grid;
    
    private Button close;
    
    public CompanyContractWin(long company){
        initDlg();
        loadData(company);
    }
    
    private void initDlg(){   
        ui = Element.getUI();
        language = ui.getLanguageUser();
        ResponsiveLayout content = new ResponsiveLayout();
            Element.cfgLayoutComponent(content);
        
        add = new Button(language.getProperty("companyContractWin.buttonAdd"));
            Element.cfgComponent(add);
            add.setStyleName(ValoTheme.BUTTON_PRIMARY);
            add.addClickListener(eveny -> {
                close();
                ui.addWindow(new CompanyContractModal(ui.getControllerCompany().getRepository().getOne(idCompany)));
            });
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.TOP_RIGHT);
            Element.cfgLayoutComponent(row1,true,false);
            row1.addColumn().withDisplayRules(12,6,4,3).withComponent(add);
            
        grid  = new Grid<>();
            Element.cfgComponent(grid);
            grid.setHeight(Element.windowHeightPx(250)+"px");
            grid.setColumnResizeMode(ColumnResizeMode.ANIMATED);
            grid.setSelectionMode(Grid.SelectionMode.SINGLE);
            grid.addComponentColumn(this::buildEditButton).setMaximumWidth(50);
            grid.addColumn(companyContract -> {return companyContract.getContractStartDate(ui.getTimeZone());},new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("companyContractWin.gridColumnContractStartDate"));
            grid.addColumn(companyContract -> {return companyContract.getContractEndDate(ui.getTimeZone());},new DateRenderer(new SimpleDateFormat(language.getProperty("generalOptions.formatDateTime")))).setCaption(language.getProperty("companyContractWin.gridColumnContractEndDate"));
            grid.addColumn(CompanyContract::getContractGracePeriod).setCaption(language.getProperty("companyContractWin.gridColumnContractGracePeriod"));
            grid.addColumn(CompanyContract::getObjContractType).setCaption(language.getProperty("companyContractWin.gridColumnContractType"));
            grid.addColumn(CompanyContract::getDistributorName).setCaption(language.getProperty("companyContractWin.gridColumnDistributorName"));
            grid.addColumn(CompanyContract::getDistributorEmail).setCaption(language.getProperty("companyContractWin.gridColumnDistributorEmail"));
        ResponsiveRow row2 = content.addRow().withAlignment(Alignment.TOP_CENTER);
            Element.cfgLayoutComponent(row2,true,false);
            row2.addColumn().withDisplayRules(12,12,12,12).withComponent(grid);
        
        close = new Button(language.getProperty("companyContractWin.buttonClose"));
            Element.cfgComponent(close);
            close.addStyleName(ValoTheme.BUTTON_FRIENDLY);
            close.addClickListener(event -> {close();});
        ResponsiveRow row3 = content.addRow().withAlignment(Alignment.TOP_RIGHT);
            Element.cfgLayoutComponent(row3,true,false);
            row3.addColumn().withDisplayRules(12,6,4,3).withComponent(close);
        
        VerticalLayout main = new VerticalLayout();
            Element.cfgLayoutComponent(main,true,true);
            main.addComponent(content);
        
        setContent(main);
        setModal(true);
        setClosable(true);
        setResizable(false);
        setCaptionAsHtml(true);
        setWidth(Element.windowWidthPercent());
        addStyleName(ExtrasCSS.PANEL_FRIENDLY);
        setCaption(language.getProperty("companyContractWin.caption"));
    }
    
    private void loadData(long company){
        try{
            Company objCompany = ui.getControllerCompany().getRepository().getOne(company);
            idCompany = objCompany.getId();
            grid.setItems(objCompany.getListCompanyContracts());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    private Button buildEditButton(CompanyContract obj){
        Button button = new Button(VaadinIcons.EDIT);
            button.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            button.setDescription(language.getProperty("companyContractWin.gridEditButtonDescription"));
            button.addClickListener(event -> {
                close();
                ui.addWindow(new CompanyContractModal(obj.getId()));
            });
        return button;
    }
}
