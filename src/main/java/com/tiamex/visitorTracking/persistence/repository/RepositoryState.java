package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.State;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryState extends JpaRepository<State,Long>{
    List<State> getByCountry(long country);
    List<State> getByCountryAndNameLike(long country, String name);
    List<State> getByName(String name);
    List<State> getByNameLike(String name);
}
