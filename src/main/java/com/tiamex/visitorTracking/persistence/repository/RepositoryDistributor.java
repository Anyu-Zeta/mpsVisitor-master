package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Distributor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryDistributor extends JpaRepository<Distributor,Long>{
    List<Distributor> getByDistributorNameLikeOrderByDistributorName(String name);
}
