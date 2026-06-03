package com.Tkmanager.TaskManager.Repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.Tkmanager.TaskManager.User.userData;


@Repository
public interface userDataRepository extends MongoRepository<userData,String> {
    
    @Query("{'userEmail': ?0}")
    Optional<userData> findByuserEmail(String userEmail);

}
