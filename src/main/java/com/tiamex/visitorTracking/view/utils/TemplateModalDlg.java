package com.tiamex.visitorTracking.view.utils;

import com.jarektoro.responsivelayout.ResponsiveLayout;
import com.jarektoro.responsivelayout.ResponsiveRow;
import com.tiamex.visitorTracking.VisitorTrackingUI;
import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Button;
import com.vaadin.ui.Panel;
import com.vaadin.ui.VerticalLayout;
import com.vaadin.ui.themes.ValoTheme;
import java.util.Properties;

/** @author cerimice **/
/** @company tiamex **/

public abstract class TemplateModalDlg extends Panel{
    
    protected VisitorTrackingUI ui;
    protected Properties language;
    protected long id;
    
    protected VerticalLayout contentLayout;
    protected VerticalLayout main;
    protected Button delete;
    protected Button accept;
    protected Button cancel;
    
    public TemplateModalDlg(){
        initDlg();
    }
    
    private void initDlg(){
        ui = Element.getUI();
        language = ui.getLanguageUser();
        ResponsiveLayout actions = new ResponsiveLayout();
        
        delete = new Button(language.getProperty("templateModalDlg.buttonDelete"));
            Element.cfgComponent(delete);
            delete.setStyleName(ValoTheme.BUTTON_FRIENDLY);
            delete.setVisible(false);
        accept = new Button(language.getProperty("templateModalDlg.buttonAccept"));
            Element.cfgComponent(accept);
            accept.addClickListener((Button.ClickEvent event) -> {buttonAcceptEvent();});
            accept.setStyleName(ValoTheme.BUTTON_PRIMARY);
            accept.addStyleName(ExtrasCSS.CARD_1);
        cancel = new Button(language.getProperty("templateModalDlg.buttonCancel"));
            Element.cfgComponent(cancel);
            cancel.addClickListener((Button.ClickEvent event) -> {buttonCancelEvent();});
            cancel.setStyleName(ValoTheme.BUTTON_DANGER);
            cancel.addStyleName(ExtrasCSS.CARD_1);
        ResponsiveRow row1 = actions.addRow().withAlignment(Alignment.BOTTOM_RIGHT);
            Element.cfgLayoutComponent(row1,true,true);
            row1.addColumn().withDisplayRules(12,2,2,2).withComponent(delete);
            row1.addColumn().withDisplayRules(12,2,2,2).withComponent(cancel);
            row1.addColumn().withDisplayRules(12,2,2,2).withComponent(accept);
        
        contentLayout = new VerticalLayout();
            Element.cfgLayoutComponent(contentLayout,false,false);
        
        main = new VerticalLayout();
            Element.cfgLayoutComponent(main,true,true);
            main.addComponent(contentLayout);
            main.addComponent(actions);
            main.setComponentAlignment(contentLayout,Alignment.MIDDLE_CENTER);
        
        this.setContent(main);
        this.setCaptionAsHtml(true);
        this.addStyleName(ExtrasCSS.PANEL_FRIENDLY);
        this.setHeight(Element.windowHeightPx());
    }
    
    protected abstract void buttonCancelEvent();
    protected abstract void loadData(long id);
    protected abstract void buttonAcceptEvent();
}
