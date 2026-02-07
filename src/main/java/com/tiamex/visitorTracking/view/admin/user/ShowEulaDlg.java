package com.tiamex.visitorTracking.view.admin.user;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingApplication;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.persistence.model.UserAcceptEula;
import com.tiamex.visitorTracking.report.base.pdf.CreateEULA;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.ShowPDFDlg;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.vaadin.server.StreamResource;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Label;
import com.vaadin.ui.UI;
import com.vaadin.ui.themes.ValoTheme;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.logging.Logger;

/*
@author cerimice
@Company Tiamex
*/
public class ShowEulaDlg extends TemplateModalWin{
    
    public ShowEulaDlg(boolean show){
        initDlg();
        delete.setCaption(language.getProperty("showEulaDlg.buttonDelete"));
        accept.setCaption(language.getProperty("showEulaDlg.buttonAccept"));
        accept.setVisible(show);
        cancel.setCaption(language.getProperty("showEulaDlg.buttonCancel"));
        cancel.setVisible(show);
    }
    
    private void initDlg(){
        
        ResponsiveLayout content = new ResponsiveLayout();
            content.setWidth("100%");
        Label label = new Label();
            Element.cfgComponent(label);
            label.addStyleName(ValoTheme.LABEL_H1);
            label.addStyleName(ValoTheme.LABEL_COLORED);
            label.addStyleName(ValoTheme.LABEL_BOLD);
            label.addStyleName(ValoTheme.LABEL_HUGE);
            label.addStyleName(ValoTheme.LABEL_NO_MARGIN);
        
        String eula = "";
        try{for(String cad:Files.readAllLines(new File(VisitorTrackingApplication.getBaseDir()+"/legal/"+language.getProperty("generalOptions.nameLanguage")+"/eula.leg").toPath())){eula += cad;}}catch (IOException ex){eula = "Problems on load data";}
        Label labelEula = new Label(eula);
            Element.cfgComponent(labelEula);
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            row1.setMargin(true);
            row1.setHorizontalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row1.setVerticalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(label);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(labelEula);
        contentLayout.addComponent(content);
        setCaption("<b>"+language.getProperty("showEulaDlg.caption")+"</b>");
        setWidth("75%");
        setHeight("75%");
    }

    @Override protected void loadData(long id){}

    @Override
    protected void buttonDeleteEvent(){
        try{
            ui.addWindow(new ShowPDFDlg(new StreamResource(new CreateEULA(ui.getLanguageUser()),(Utils.getFormatIdLong()+".pdf").replace(" ", ""))));
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
        }
    }

    @Override
    protected void buttonAcceptEvent(){
        try{
            User objUser = ui.getControllerUser().getRepository().getOne(ui.getUser().getId());
                objUser.setAcceptEULA(true);
            ui.getControllerUser().save(objUser);
            
            UserAcceptEula objUserAcceptEula = new UserAcceptEula();
                objUserAcceptEula.setId(0);
                objUserAcceptEula.setDate(Utils.getDateUniversal());
                objUserAcceptEula.setUser(objUser.getId());
                objUserAcceptEula.setIp(UI.getCurrent().getPage().getWebBrowser().getAddress());
                objUserAcceptEula.setBrowserApplication(UI.getCurrent().getPage().getWebBrowser().getBrowserApplication());
                objUserAcceptEula.setBrowserVersion(UI.getCurrent().getPage().getWebBrowser().getBrowserVersion());
                objUserAcceptEula.setTimeZoneId(UI.getCurrent().getPage().getWebBrowser().getTimeZoneId());
            ui.getControllerUserAcceptEula().save(objUserAcceptEula);
            close();
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
        }
    }

    @Override
    protected void buttonCancelEvent(){
        try{
            User objUser = ui.getControllerUser().getRepository().getOne(ui.getUser().getId());
                objUser.setAcceptEULA(false);
            ui.getControllerUser().save(objUser);
            ui.getSession().close();
            ui.getPage().reload();
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
        }
    }
}