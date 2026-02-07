package com.tiamex.visitorTracking.view.admin.blackList;

import com.tiamex.visitorTracking.persistence.model.BlackList;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
public final class BlackListDlg extends TemplateDlg<BlackList>{
    
    public BlackListDlg(){
        
        searchField.setPlaceholder(language.getProperty("blackListDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveBlackList).setCaption(language.getProperty("blackListDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addColumn(BlackList::getId).setCaption("");
        grid.addColumn(BlackList::getName).setCaption(language.getProperty("blackListDlg.gridColumnName"));
        grid.addColumn(BlackList::getUser).setCaption(language.getProperty("blackListDlg.gridColumnUser"));
        grid.addColumn(BlackList::getCreationDate).setCaption(language.getProperty("blackListDlg.gridColumnCreationDate"));
        setCaption(language.getProperty("blackListDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveBlackList(BlackList obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("blackListDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    BlackList objBlackList = ui.getControllerBlackList().getRepository().findById(obj.getId()).get();
                        objBlackList.setActive(!obj.isActive());
                    ui.getControllerBlackList().save(objBlackList);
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
            grid.setItems(ui.getControllerBlackList().getRepository().getByCompanyAndNameLikeOrderByName(ui.getCompany().getId(),searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new BlackListModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(BlackList obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new BlackListModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
