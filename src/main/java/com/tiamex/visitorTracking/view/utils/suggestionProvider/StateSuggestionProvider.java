package com.tiamex.visitorTracking.view.utils.suggestionProvider;

import com.tiamex.visitorTracking.controller.ControllerState;
import com.tiamex.visitorTracking.persistence.model.State;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteQuery;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteSuggestion;
import eu.maxschuster.vaadin.autocompletetextfield.provider.CollectionSuggestionProvider;
import eu.maxschuster.vaadin.autocompletetextfield.provider.MatchMode;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;

/*
* @author cerimice
*/
public class StateSuggestionProvider extends CollectionSuggestionProvider{
    
    @Autowired private ControllerState controllerState;
    
    public StateSuggestionProvider(List<String> stateIds){
        super(stateIds,MatchMode.CONTAINS,true);
    }
    
    @Override
    public Collection<AutocompleteSuggestion> querySuggestions(AutocompleteQuery query){
        Collection<AutocompleteSuggestion> suggestions = super.querySuggestions(query);
        int i = 0;
        for(AutocompleteSuggestion suggestion:suggestions){
            try{
                State objState = Element.getUI().getControllerState().getRepository().getOne(new Long(suggestion.getValue().split("&&")[1]));
                suggestion.setValue(objState.toString());
                suggestion.setDescription(objState.getObjCountry().getInitials());
                suggestion.setData(objState);
            }catch (Exception ex){
                Logger.getLogger(StateSuggestionProvider.class.getName()).log(Utils.nivelLoggin(), null, ex);
            }
        }
        return suggestions;
    }
}
