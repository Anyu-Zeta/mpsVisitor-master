package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.CompanyCustomfield;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryCompanyCustomfield extends JpaRepository<CompanyCustomfield,Long>{
    Optional<CompanyCustomfield> getByCompany(long id);
}
