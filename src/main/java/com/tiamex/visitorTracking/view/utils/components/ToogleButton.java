package com.tiamex.visitorTracking.view.utils.components;

import com.vaadin.server.Resource;
import com.vaadin.server.ThemeResource;
import com.vaadin.ui.Button;
import com.vaadin.ui.themes.ValoTheme;

/**
 * @author cerimice
 */
public final class ToogleButton extends Button{
    private boolean value;
    public boolean getValue(){return value;}
    public void setValue(boolean setValue){
        value = setValue;
        if(value){setIcon(iconActive);}else{setIcon(iconNoActive);}
    }
    
    private Resource iconActive;
    public void setIconActive(Resource value){iconActive = value;}
    
    private Resource iconNoActive;
    public void setIconNoActive(Resource value){iconNoActive = value;}

    public ToogleButton(){
        init();
        setValue(false);
    }
    
    public ToogleButton(boolean value){
        init();
        setValue(value);
    }
    
    private void init(){
        iconActive = new ThemeResource("icons/unlock.png");
        iconNoActive = new ThemeResource("icons/lock.png");
        addStyleName(ValoTheme.BUTTON_ICON_ONLY);
        addClickListener(event -> setValue(!value));
    }
}
