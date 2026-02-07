package com.tiamex.visitorTracking.persistence.repository;


import com.tiamex.visitorTracking.persistence.model.Company;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryCompany extends JpaRepository<Company,Long>{
    public List<Company> getByCompanyNameLikeOrderByCompanyName(String name);
}