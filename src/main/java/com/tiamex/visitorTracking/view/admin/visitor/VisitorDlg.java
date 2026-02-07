package com.tiamex.visitorTracking.view.admin.visitor;

import com.tiamex.visitorTracking.persistence.model.Visitor;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
public final class VisitorDlg extends TemplateDlg<Visitor>{
    
    public VisitorDlg(){
        
        searchField.setPlaceholder(language.getProperty("visitorDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveVisitor).setCaption(language.getProperty("visitorDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addColumn(Visitor::getName).setCaption(language.getProperty("visitorDlg.gridColumnName"));
        grid.addColumn(Visitor::getEmail).setCaption(language.getProperty("visitorDlg.gridColumnEmail"));
        setCaption(language.getProperty("visitorDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveVisitor(Visitor obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("visitorDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Visitor objVisitor = ui.getControllerVisitor().getRepository().findById(obj.getId()).get();
                        objVisitor.setActive(!obj.isActive());
                    ui.getControllerVisitor().save(objVisitor);
                    updateDlg();
                }catch(Exception ex){
                    Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
                }
            });
        return component;
    }
    
    @Override
    protected void buttonSearchEvent(){
        try{
            grid.setItems(ui.getControllerVisitor().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new VisitorModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Visitor obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new VisitorModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
