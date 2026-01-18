package com.example.Quora_Backend.services;

import com.example.Quora_Backend.dtos.QuestionRequestDTO;
import com.example.Quora_Backend.dtos.QuestionResponseDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IQuestionService {
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO);
    public Mono<QuestionResponseDTO> getQuestionById(String id);
    public Flux<QuestionResponseDTO> getAllQuestion(long page,long size);
    public Mono<QuestionResponseDTO> deleteQuestionById(String id);
    public Flux<QuestionResponseDTO> searchQuestions(String query, int offset, int size);

    // whenever getQuestionById is called view count should be increased via Eventual consistency or Immediate Consistency
}
