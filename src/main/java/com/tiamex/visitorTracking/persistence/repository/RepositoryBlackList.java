package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.BlackList;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryBlackList extends JpaRepository<BlackList,Long>{
    List<BlackList> getByCompanyAndNameLikeOrderByName(long company,String name);
    List<BlackList> getByCompanyAndNameLikeAndActiveOrderByName(long company,String name, boolean active);
}
