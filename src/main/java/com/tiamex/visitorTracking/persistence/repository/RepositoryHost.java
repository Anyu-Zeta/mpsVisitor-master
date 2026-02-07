package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Host;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryHost extends JpaRepository<Host,Long>{
    List<Host> getByEmail(String email);
    List<Host> getByCompanyAndNameLikeOrderByName(long company,String name);
}
