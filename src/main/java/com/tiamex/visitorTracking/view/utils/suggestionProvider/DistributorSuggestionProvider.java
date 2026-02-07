package com.tiamex.visitorTracking.view.utils.suggestionProvider;

import com.tiamex.visitorTracking.persistence.model.Distributor;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.utils.Element;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteQuery;
import eu.maxschuster.vaadin.autocompletetextfield.AutocompleteSuggestion;
import eu.maxschuster.vaadin.autocompletetextfield.provider.CollectionSuggestionProvider;
import eu.maxschuster.vaadin.autocompletetextfield.provider.MatchMode;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/*
* @author cerimice
*/
public class DistributorSuggestionProvider extends CollectionSuggestionProvider{
    
    public DistributorSuggestionProvider(List<String> distributorIds){
        super(distributorIds,MatchMode.CONTAINS,true);
    }
    
    @Override
    public Collection<AutocompleteSuggestion> querySuggestions(AutocompleteQuery query){
        Collection<AutocompleteSuggestion> suggestions = super.querySuggestions(query);
        int i = 0;
        for(AutocompleteSuggestion suggestion:suggestions){
            try{
                Distributor objDistributor = Element.getUI().getControllerDistributor().getRepository().getOne(new Long(suggestion.getValue().split("&&")[1]));
                suggestion.setValue(objDistributor.toString());
                suggestion.setDescription(objDistributor.getDistributorEmail()+" | "+objDistributor.getDistributorPhone());
                suggestion.setData(objDistributor);
            }catch(Exception ex){
                Logger.getLogger(DistributorSuggestionProvider.class.getName()).log(Utils.nivelLoggin(), null, ex);
            }
        }
        return suggestions;
    }
}
