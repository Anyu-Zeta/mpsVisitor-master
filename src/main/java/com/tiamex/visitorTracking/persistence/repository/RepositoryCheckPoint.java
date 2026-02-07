package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.CheckPoint;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryCheckPoint extends JpaRepository<CheckPoint,Long>{
    List<CheckPoint> getByCompanyAndNameLikeOrderByName(long company,String name);
}
