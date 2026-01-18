package com.example.Quora_Backend.repositories;

import com.example.Quora_Backend.entity.Question;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface QuestionRepository extends ReactiveMongoRepository<Question,String> {
    // more than one record, it processes data in stream, producer capability of publish more than one data
//    Flux<Question> findByAuthorId(String authorId);
//    Mono<Long> countByAuthorId(String authorId);
    @Query("{ '$or': [ { 'title' : { $regex: ?0, $options: 'i' } }, { 'content' : { $regex: ?0, $options: 'i' } } ] }")
    Flux<Question> findByTitleOrContentContainingIgnoreCase(String query, Pageable pageable);
}
