package com.myproject.learning.grpc.client.service;

import com.myproject.learning.grpc.client.proto.*;
import io.grpc.ManagedChannel;
import org.springframework.grpc.client.GrpcChannelFactory;
import org.springframework.stereotype.Service;

@Service
public class HelloGrpcService {

    private final HelloServiceGrpc.HelloServiceBlockingStub stub;

    public HelloGrpcService(GrpcChannelFactory channelFactory) {
        ManagedChannel channel = channelFactory.createChannel("hello-server");
        this.stub = HelloServiceGrpc.newBlockingStub(channel);
    }

    public String sayHello(String name) {
        HelloRequest request = HelloRequest.newBuilder()
                .setName(name)
                .build();
        HelloResponse response = stub.sayHello(request);
        return response.getMessage();
    }

    public GetUserDetailResponse getUserDetail(String userId) {
        GetUserDetailRequest request = GetUserDetailRequest.newBuilder()
                .setUserId(userId)
                .build();
        return stub.getUserDetail(request);
    }
}
