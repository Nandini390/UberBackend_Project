package org.example.uberreviewservice.Adapters;

import lombok.Getter;
import lombok.Setter;
import org.example.uberprojectentityservice.Models.Review;
import org.example.uberreviewservice.Dtos.CreateReviewDto;

public interface CreateReviewDtoToReviewAdapter {
     public Review convertDto(CreateReviewDto createReviewDto);
}
