package com.example.Quora_Backend.controllers;

import com.example.Quora_Backend.dtos.QuestionRequestDTO;
import com.example.Quora_Backend.dtos.QuestionResponseDTO;
import com.example.Quora_Backend.services.IQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionController {
    // get question by author
    // in reactive programming we return instead of ResponseEntity<> to Flux<> or Mono<>
//    @GetMapping("/author/{authorId}")
//    public Flux<QuestionResponseDTO> getQuestionsByAuthor(@PathVariable String authorId) throws Exception{
//        throw new Exception("Method not implemented");
//    }
    private final IQuestionService questionService;

    @PostMapping()
    public Mono<QuestionResponseDTO> createQuestion(@RequestBody QuestionRequestDTO questionRequestDTO){
        return questionService.createQuestion(questionRequestDTO)
                .doOnSuccess(System.out::println)
                .doOnError(error-> System.out.println("Error while creating question"+error));
    }

    @GetMapping("/{id}")
    public Mono<QuestionResponseDTO> getQuestionById(@PathVariable String id){
        return questionService.getQuestionById(id)
                .doOnSuccess(response -> System.out.println("Controller Successfully getting question"+response))
                .doOnError(error -> System.out.println("Controller Error occured while getting question"+error));
    }

    @GetMapping()
    public Flux<QuestionResponseDTO> getAllQuestion(@RequestParam(defaultValue = "0") long page, @RequestParam(defaultValue = "10") long size){
        // uses offset base pagination
        return questionService.getAllQuestion(page,size);
    }

    @DeleteMapping("/{id}")
    public Mono<QuestionResponseDTO> deleteQuestionById(@PathVariable String id){
        return null;
    }

    @GetMapping("/search")
    public Flux<QuestionResponseDTO> searchQuestions(@RequestParam String query, @RequestParam(defaultValue = "0") int offset, @RequestParam(defaultValue = "10") int size){
        return questionService.searchQuestions(query,offset,size)
                .doOnError( error -> System.out.println("Error from controller layer"+error) )
                .doOnComplete( () -> System.out.println("completed from controller layer") );
    }

    @GetMapping("/tag/{tag}")
    public Flux<QuestionResponseDTO> getQuestionByTag(@PathVariable String tag,@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        throw new UnsupportedOperationException("Not implemented");
    }
}


//    1. getquestionbyid
//    2. getallquestion
//    3. deletequestionbyid
//    4. searchQuestion
//    5. getquestionsbytag