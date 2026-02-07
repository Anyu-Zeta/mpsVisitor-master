package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Location;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryLocation extends JpaRepository<Location,Long>{
    List<Location> getByCompanyAndNameLikeOrderByName(long company,String name);
}
