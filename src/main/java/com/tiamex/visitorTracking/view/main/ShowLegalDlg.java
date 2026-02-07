package com.tiamex.visitorTracking.view.main;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingApplication;
import com.tiamex.visitorTracking.view.utils.Element;
import com.tiamex.visitorTracking.view.utils.TemplateModalWin;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Label;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;

/*
@author cerimice
@Company Tiamex
*/
public class ShowLegalDlg extends TemplateModalWin{
    
    public ShowLegalDlg(String document,Properties language){
        this.language = language;
        initDlg(document);
        delete.setVisible(false);
        accept.setVisible(false);
        cancel.setVisible(false);
    }
    
    private void initDlg(String document){
        
        ResponsiveLayout content = new ResponsiveLayout();
            content.setWidth("100%");
        String legal = "";
        try{for(String cad:Files.readAllLines(new File(VisitorTrackingApplication.getBaseDir()+"/legal/"+language.getProperty("generalOptions.nameLanguage")+"/"+document).toPath())){legal += cad;}}catch (IOException ex){legal = "Problems on load data";}
        Label labelEula = new Label(legal);
            Element.cfgComponent(labelEula);
        ResponsiveRow row1 = content.addRow().withAlignment(Alignment.MIDDLE_CENTER);
            row1.setMargin(true);
            row1.setHorizontalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row1.setVerticalSpacing(ResponsiveRow.SpacingSize.SMALL,true);
            row1.addColumn().withDisplayRules(12,12,12,12).withComponent(labelEula);
        contentLayout.addComponent(content);
        setCaption("");
        setWidth("75%");
        setHeight("75%");
    }

    @Override protected void loadData(long id){}
    @Override protected void buttonDeleteEvent(){}
    @Override protected void buttonAcceptEvent(){}
    @Override protected void buttonCancelEvent(){}
}