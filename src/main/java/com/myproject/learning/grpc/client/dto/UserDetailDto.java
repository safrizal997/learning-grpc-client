package com.myproject.learning.grpc.client.dto;

import lombok.Builder;

@Builder
public record UserDetailDto(
        String userId,
        String name,
        String email,
        int age,
        String phone
) {}
