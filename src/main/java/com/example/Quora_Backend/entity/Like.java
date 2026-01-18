package com.example.Quora_Backend.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "likes")
public class Like extends BaseEntity{
    private String targetId;

    // REPLACE the string with ENUM
    private String targetType; // QUESTION, ANSWER

    private Boolean isLike; // true, false (either its like or dislike)

}
