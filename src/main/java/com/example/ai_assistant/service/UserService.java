package com.example.ai_assistant.service;

import com.example.ai_assistant.model.UserModel;
import com.example.ai_assistant.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository){this.repository = repository;}

    public UserModel addPrompt(UserModel prompt){
        String response = "This is the response from Gemini";

        prompt.setResponse(response);

        return repository.save(prompt);
    }
    public UserModel getPrompt(String id){
        return repository.findById(id).get();
    }

}