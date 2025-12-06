package com.interview.movieReview.user.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUserRequest {
    private String email;
    private Boolean isActive;
    private Long branchId;
    private Long departmentId;
}
