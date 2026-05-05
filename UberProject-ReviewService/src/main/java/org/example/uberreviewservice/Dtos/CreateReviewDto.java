package org.example.uberreviewservice.Dtos;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateReviewDto {
    @NotBlank(message = "content is required")
    private String content;
    @NotNull(message = "rating is required")
    @DecimalMin(value = "1.0", message = "rating must be at least 1.0")
    @DecimalMax(value = "5.0", message = "rating must be at most 5.0")
    private Double rating;
    @NotNull(message = "bookingId is required")
    private UUID bookingId;
}
