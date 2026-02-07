package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.UserAcceptEula;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryUserAcceptEula extends JpaRepository<UserAcceptEula,Long>{
}
