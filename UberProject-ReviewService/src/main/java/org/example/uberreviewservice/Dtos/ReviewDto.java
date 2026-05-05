package org.example.uberreviewservice.Dtos;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewDto {
    private UUID id;
    private String content;
    private Double rating;
    private UUID booking;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
