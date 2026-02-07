package com.tiamex.visitorTracking.view.admin.checkPoint;

import com.tiamex.visitorTracking.persistence.model.CheckPoint;
import com.tiamex.visitorTracking.report.base.pdf.CreateCodeQR;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.ShowPDFDlg;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.StreamResource;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Level;
import java.util.logging.Logger;

/** @author cerimice **/

public final class CheckPointDlg extends TemplateDlg<CheckPoint>{
    
    public CheckPointDlg(){
        
        searchField.setPlaceholder(language.getProperty("checkPointDlg.searchField"));
        grid.addComponentColumn(this::buildButtonCreateCodeQR).setMaximumWidth(100);
        grid.addComponentColumn(this::buildButtonChangeActiveCheckPoint).setCaption(language.getProperty("checkPointDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addColumn(CheckPoint::getName).setCaption(language.getProperty("checkPointDlg.gridColumnName"));
        grid.addColumn(CheckPoint::getDescription).setCaption(language.getProperty("checkPointDlg.gridColumnDescription"));
        setCaption(language.getProperty("checkPointDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveCheckPoint(CheckPoint obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("checkPointDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    CheckPoint objCheckPoint = ui.getControllerCheckPoint().getRepository().findById(obj.getId()).get();
                        objCheckPoint.setActive(!obj.isActive());
                    ui.getControllerCheckPoint().save(objCheckPoint);
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    private Button buildButtonCreateCodeQR(CheckPoint obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setIcon(VaadinIcons.QRCODE);
            component.addClickListener(event -> {
                try{
                    ui.addWindow(new ShowPDFDlg(new StreamResource(new CreateCodeQR(language,obj),(Utils.getFormatIdLong()+".pdf").replace(" ",""))));
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }

    @Override
    protected void buttonSearchEvent(){
        try{
            grid.setItems(ui.getControllerCheckPoint().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new CheckPointModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override
    protected void eventEditButtonGrid(CheckPoint obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new CheckPointModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Level.INFO,null,ex.getMessage());
            throw ex;
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}