package com.tiamex.visitorTracking.view.utils;

import com.tiamex.visitorTracking.view.utils.components.ExtrasCSS;
import com.vaadin.server.ThemeResource;
import com.vaadin.shared.ui.ContentMode;
import com.vaadin.ui.Alignment;
import com.vaadin.ui.Image;
import com.vaadin.ui.Label;
import com.vaadin.ui.VerticalLayout;

/**
 *
 * @author fenriv
 */
public class CardButton extends VerticalLayout{
    
    private Image icon;
    private final String resource;
    private Label title;
    private final String caption;
    
    public CardButton(String resource, String caption){
        this.resource = resource;
        this.caption = caption;
        initC();
    }

    private void initC(){
        
        ThemeResource image = new ThemeResource(this.resource);
        
        icon = new Image(null, image);
            icon.setHeight("128px");
        title = new Label("<center><b>"+caption+"</b></center>", ContentMode.HTML);
            title.setWidth("100%");
        
        this.addComponent(icon);
        this.addComponent(title);
        this.setComponentAlignment(icon,Alignment.MIDDLE_CENTER);
        this.setComponentAlignment(title,Alignment.MIDDLE_CENTER);
        
        this.setSpacing(false);
        this.setMargin(false);
        this.addStyleName(ExtrasCSS.CARD_1);
        this.addStyleName(ExtrasCSS.V_LAYOUT_WHITE);
        
        this.setWidth("100%");
        
    }
}
