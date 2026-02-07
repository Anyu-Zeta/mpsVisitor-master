package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.CheckPointRecord;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RepositoryCheckPointRecord extends JpaRepository<CheckPointRecord,Long>{
    
    @Query("SELECT t FROM CheckPointRecord t WHERE t.company IN (?1) AND (t.checkDate BETWEEN ?2 AND ?3) ORDER BY t.checkDate")
    List<CheckPointRecord> getListCheckPointRecord(long company,LocalDateTime startDate,LocalDateTime endDate);
    
}
