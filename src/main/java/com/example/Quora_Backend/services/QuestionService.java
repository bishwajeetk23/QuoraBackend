package com.example.Quora_Backend.services;


import com.example.Quora_Backend.adapter.QuestionMapper;
import com.example.Quora_Backend.dtos.QuestionRequestDTO;
import com.example.Quora_Backend.dtos.QuestionResponseDTO;
import com.example.Quora_Backend.entity.Question;
import com.example.Quora_Backend.repositories.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class QuestionService implements IQuestionService{

    private final QuestionRepository questionRepository;

    @Override
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO) {
        Question question = Question.builder()
                .title(questionRequestDTO.getTitle())
                .content(questionRequestDTO.getContent())
                .build();

        return questionRepository.save(question)
                .map(QuestionMapper::entityToQuestionResponseDTO)
                .doOnSuccess( response -> System.out.print("Question created successfully !!!"+response))
                .doOnError( error -> System.out.print("Error creating question !!!"+error));
    }

    @Override
    public Mono<QuestionResponseDTO> getQuestionById(String id) {
        return questionRepository.findById(id)
                .map(QuestionMapper::entityToQuestionResponseDTO)
                .doOnSuccess(response -> System.out.println("Successfully getting question"+response))
                .doOnError(error -> System.out.println("Error occured while getting question"+error));
    }

    @Override
    public Flux<QuestionResponseDTO> getAllQuestion(long page,long size) {
        long offset = page*size;
        return questionRepository.findAll().skip(offset).take(size).map(QuestionMapper::entityToQuestionResponseDTO);
    }

    @Override
    public Mono<QuestionResponseDTO> deleteQuestionById(String id) {
        // delete if exist and what should be the best practice to make it idempotent.
        // explore -> deletion return Mono<Void> then what should be returned as per best practice
        Mono<Void> question =  questionRepository.deleteById(id);
       return null;
    }

    @Override
    public Flux<QuestionResponseDTO> searchQuestions(String query, int offset, int size) {
        return questionRepository.findByTitleOrContentContainingIgnoreCase(query, PageRequest.of(offset,size))
                .map(QuestionMapper::entityToQuestionResponseDTO)
                .doOnError( error -> System.out.println("Error while searching"+error))
                .doOnComplete(() -> System.out.println("Question searched completed!"));
    }
}
