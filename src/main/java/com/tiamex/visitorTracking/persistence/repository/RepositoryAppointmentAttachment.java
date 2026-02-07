package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.AppointmentAttachment;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryAppointmentAttachment extends JpaRepository<AppointmentAttachment,Long>{
}
