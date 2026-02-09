package com.example.ai_assistant.repository;

import com.example.ai_assistant.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<UserModel, String> {

}
