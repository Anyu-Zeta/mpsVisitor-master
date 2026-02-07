package com.tiamex.visitorTracking.view.admin.distributor;

import com.tiamex.visitorTracking.persistence.model.Distributor;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateDlg;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;
import java.util.logging.Logger;

/** @author cerimice **/
public final class DistributorDlg extends TemplateDlg<Distributor>{
    
    public DistributorDlg(){
        
        searchField.setPlaceholder(language.getProperty("distributorDlg.searchField"));
        if(ui.getUser().getObjUserGroup().isUser()){grid.removeAllColumns();}
        grid.addComponentColumn(this::buildButtonChangeActiveDistributor).setCaption(language.getProperty("distributorDlg.gridColumnStatus")).setMaximumWidth(100);
        grid.addColumn(Distributor::getDistributorName).setCaption(language.getProperty("distributorDlg.gridColumnDistributorName"));
        grid.addColumn(Distributor::getDistributorEmail).setCaption(language.getProperty("distributorDlg.gridColumnDistributorEmail"));
        grid.addColumn(Distributor::getDistributorPhone).setCaption(language.getProperty("distributorDlg.gridColumnDistributorPhone"));
        grid.addColumn(Distributor::getSellerFullName).setCaption(language.getProperty("distributorDlg.gridColumnSellerFullName"));
        grid.addColumn(Distributor::getSellerEmail).setCaption(language.getProperty("distributorDlg.gridColumnSellerEmail"));
        grid.addColumn(Distributor::getSellerPhone).setCaption(language.getProperty("distributorDlg.gridColumnSellerPhone"));
        setCaption(language.getProperty("distributorDlg.caption"));
        updateDlg();
    }
    
    private Button buildButtonChangeActiveDistributor(Distributor obj){
        Button component = new Button();
            Element.cfgComponent(component);
            component.addStyleName(ValoTheme.BUTTON_ICON_ONLY);
            component.setDescription(language.getProperty("distributorDlg.gridColumnStatus"));
            if(obj.isActive()){component.setIcon(VaadinIcons.CIRCLE);}else{component.setIcon(VaadinIcons.CIRCLE_THIN);}
            component.addClickListener(event -> {
                try{
                    Distributor objDistributor = ui.getControllerDistributor().getRepository().findById(obj.getId()).get();
                        objDistributor.setActive(!obj.isActive());
                    ui.getControllerDistributor().save(objDistributor);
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
            grid.setItems(ui.getControllerDistributor().getRepository().getByDistributorNameLikeOrderByDistributorName(searchField.getValue()+"%"));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }

    @Override
    protected void buttonAddEvent(){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new DistributorModalDlg());
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override
    protected void eventEditButtonGrid(Distributor obj){
        try{
            ui.getFactoryView().getMainPanel().setMainContent(new DistributorModalDlg(obj.getId()));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(),ex.getMessage());
        }
    }
    
    @Override protected void buttonDataImportEvent(){}
    @Override protected void buttonDataExportEvent(){}
}
