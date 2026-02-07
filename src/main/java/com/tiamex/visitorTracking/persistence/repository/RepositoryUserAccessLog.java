package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.UserAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryUserAccessLog extends JpaRepository<UserAccessLog,Long>{
}
