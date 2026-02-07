package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Appointment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryAppointment extends JpaRepository<Appointment,Long>{
    //List<Appointment> getByHostAndVisitorNameLike(long host,String visitorName);
    List<Appointment> getByHostAndVisitorNameLikeOrderByCreationDateDesc(long host,String visitorName);
    
}
