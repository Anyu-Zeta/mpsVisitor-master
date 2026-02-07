package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.AccessLogAttachment;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryAccessLogAttachment extends JpaRepository<AccessLogAttachment,Long>{
}
