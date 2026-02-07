package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.Visitor;
import java.util.List;
import javax.persistence.OrderBy;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryVisitor extends JpaRepository<Visitor,Long>{
    List<Visitor> getByCompanyAndNameLikeOrderByName(long company,String name);
}
