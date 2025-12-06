package com.interview.movieReview.user.dto;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private boolean isActive;
    private Set<String> roles;
    private Long branchId;
    private Long departmentId;
}
