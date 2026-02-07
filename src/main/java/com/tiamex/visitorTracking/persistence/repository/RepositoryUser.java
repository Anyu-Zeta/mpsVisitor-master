package com.tiamex.visitorTracking.persistence.repository;

import com.tiamex.visitorTracking.persistence.model.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** @author cerimice **/
public interface RepositoryUser extends JpaRepository<User,Long>{
    List<User> getByEmailOrderByEmail(String email);
    List<User> getByCompanyAndNameLikeOrderByName(long company,String name);
}
