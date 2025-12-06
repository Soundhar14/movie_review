package com.interview.movieReview.user.dto;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserRequest {
    private String username;
    private String email;
    private String password;
    private Set<String> roles;
    private Long branchId;
    private Long departmentId;
}
