package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.CompanyContractNote;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryCompanyContractNote extends JpaRepository<CompanyContractNote,Long>{
}
