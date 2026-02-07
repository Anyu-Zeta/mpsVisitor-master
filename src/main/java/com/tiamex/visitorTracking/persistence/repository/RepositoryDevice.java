package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Device;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryDevice extends JpaRepository<Device,Long>{
    List<Device> getByCompanyAndNameLikeOrderByName(long company,String name);
}
