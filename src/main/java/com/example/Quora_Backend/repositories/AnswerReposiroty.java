package com.example.Quora_Backend.repositories;

import com.example.Quora_Backend.entity.Answer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerReposiroty extends ReactiveMongoRepository<Answer,String> {
}
