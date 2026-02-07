package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.AccessLog;
import com.tiamex.visitorTracking.persistence.model.Location;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/** @author cerimice **/
public interface RepositoryAccessLog extends JpaRepository<AccessLog,Long>{
    @Query("SELECT t FROM AccessLog t WHERE t.company IN (?1) AND (t.checkIn BETWEEN ?2 AND ?3) AND (t.hostName LIKE (?4) OR t.visitorName LIKE (?4)) ORDER BY t.checkIn")
    List<AccessLog> getListReportCheckIn(long company,LocalDateTime startDate,LocalDateTime endDate,String name);
    
    @Query("SELECT t FROM AccessLog t WHERE t.company IN (?1) AND (t.checkOut BETWEEN ?2 AND ?3) AND (t.hostName LIKE (?4) OR t.visitorName LIKE (?4)) ORDER BY t.checkIn")
    List<AccessLog> getListReportCheckOut(long company,LocalDateTime startDate,LocalDateTime endDate,String name);
    
    @Query("SELECT t FROM AccessLog t WHERE t.badge IN (?1) AND t.checkOut IS NULL")
    AccessLog getByBadgeForCheckout(long badge);
    
    @Query("SELECT t FROM AccessLog t WHERE t.company IN (?1) AND t.checkOut IS NULL")
    List<AccessLog> getForCheckoutByCompany(long company);
    
    @Query("SELECT t FROM Location t WHERE (t.company IN (?1) AND t.active = 1) OR t.id = 1 ORDER BY t.name")
    List<Location> getLocationByCompany(long company);
    
    
}
