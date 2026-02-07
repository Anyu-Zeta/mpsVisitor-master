package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Badge;
import java.util.List;
import javax.persistence.OrderBy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/** @author cerimice **/
public interface RepositoryBadge extends JpaRepository<Badge,Long>{
    @Query("SELECT t FROM Badge t WHERE t.company IN (:company) AND t.name LIKE (:name) AND t.id > 1")
    @OrderBy("name") List<Badge> getByCompanyAndNameLike(long company,String name);
    
    @Query("SELECT t FROM Badge t WHERE t.company IN (:company) AND t.id > 1 AND t.active = true AND t.available = true")
    @OrderBy("name") List<Badge> getAvailableByCompany(long company);
    
    @Query("SELECT t FROM Badge t WHERE t.company IN (:company) AND t.id > 1 AND t.active = true AND t.available = false")
    @OrderBy("name") List<Badge> getUnavailableByCompany(long company);
}
