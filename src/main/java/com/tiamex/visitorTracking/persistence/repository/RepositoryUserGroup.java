package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.UserGroup;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/** @author cerimice **/
public interface RepositoryUserGroup extends JpaRepository<UserGroup,Long>{
    
    @Query("SELECT t FROM UserGroup t WHERE t.id >= ?1")
    List<UserGroup> getByUser(long id);
}
