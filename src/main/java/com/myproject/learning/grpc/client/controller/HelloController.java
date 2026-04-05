package com.myproject.learning.grpc.client.controller;

import com.myproject.learning.grpc.client.dto.UserDetailDto;
import com.myproject.learning.grpc.client.proto.GetUserDetailResponse;
import com.myproject.learning.grpc.client.service.HelloGrpcService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class HelloController {

    private final HelloGrpcService helloGrpcService;

    @PostMapping("/hello")
    public Map<String, String> sayHello(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String message = helloGrpcService.sayHello(name);
        return Map.of("message", message);
    }

    @GetMapping("/users/{userId}")
    public UserDetailDto getUserDetail(@PathVariable String userId) {
        GetUserDetailResponse response = helloGrpcService.getUserDetail(userId);
        return UserDetailDto.builder()
                .userId(response.getUserId())
                .name(response.getName())
                .email(response.getEmail())
                .age(response.getAge())
                .phone(response.getPhone())
                .build();
    }
}
