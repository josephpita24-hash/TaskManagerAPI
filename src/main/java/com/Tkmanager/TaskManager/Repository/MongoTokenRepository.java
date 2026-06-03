package com.Tkmanager.TaskManager.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.Tkmanager.TaskManager.User.MongoPersistentRememberMeToken;

import java.util.List;


public interface MongoTokenRepository extends MongoRepository<MongoPersistentRememberMeToken, String> {
    List<MongoPersistentRememberMeToken> findByUsername(String username);
}