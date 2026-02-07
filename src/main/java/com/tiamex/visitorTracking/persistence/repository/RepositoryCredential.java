package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Credential;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryCredential extends JpaRepository<Credential,Long>{
    
    List<Credential> getByIdOrderById(long id);
    List<Credential> getByNameLikeOrderByName(String name);
    List<Credential> getByHostAndNameLikeOrderByName(long host,String name);
}
