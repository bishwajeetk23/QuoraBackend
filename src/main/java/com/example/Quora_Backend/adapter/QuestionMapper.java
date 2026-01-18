package com.example.Quora_Backend.adapter;

import com.example.Quora_Backend.dtos.QuestionResponseDTO;
import com.example.Quora_Backend.entity.Question;

public class QuestionMapper {
    public static QuestionResponseDTO entityToQuestionResponseDTO(Question question){
        return QuestionResponseDTO.builder()
                .id(question.getId())
                .title(question.getTitle())
                .content(question.getContent())
                .createdAt(question.getCreatedAt())
                .build();
    }
}
