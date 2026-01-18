package com.example.Quora_Backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LikeResponseDTO {
    private String id;
    private String targetId;
    private String targetType;
    private Boolean isLike;
    private Instant createdAt;
}
