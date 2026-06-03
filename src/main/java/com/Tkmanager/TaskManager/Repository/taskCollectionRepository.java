package com.Tkmanager.TaskManager.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import com.Tkmanager.TaskManager.taskCollection.tasksEntity;

@Repository
public interface taskCollectionRepository extends MongoRepository<tasksEntity,String>{
    
    @Query("{'taskTitle': ?0}")
    Optional<tasksEntity> findBytaskTitle(String taskTitle);

    //Get all Task of user
    @Query("{ 'userEmail' : ?0 }")
    List<tasksEntity> findByuserEmail( String userEmail);

    //Get total task of user
    @Query(value = "{ 'userEmail' : ?0 }", count = true)
    Long findTotalTaskOfUser(String userEmail);

    //Check if task exist with same title and user email
    @Query("{'taskTitle': ?0, 'userEmail': ?1}")
    Optional<tasksEntity>  existsBytaskTitleAnduserEmail(String taskTitle, String userEmail);
    




}
