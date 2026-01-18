package com.example.Quora_Backend.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LikeRequestDTO {

    @NotBlank(message = "Target Id is required")
    private String targetId;

    @NotBlank(message = "Target type is required")
    private String targetType;

    @NotNull(message = "Is Like is required")
    private Boolean isLike;
}
