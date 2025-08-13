package com.openapi.swagger.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.OrdersApi;
import com.example.model.OrderRequest;
import com.example.model.OrderResponse;
import com.example.model.OrderResponse.StatusEnum;

import jakarta.validation.Valid;

@RestController
public class OrderApiController implements OrdersApi {
    @Override
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest body) {
        OrderResponse resp = new OrderResponse();
        resp.setId(UUID.randomUUID().toString());
        resp.setStatus(StatusEnum.CREATED);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @Override
    public ResponseEntity<OrderResponse> getOrder(@PathVariable("id") String id) {

        OrderResponse resp = new OrderResponse();
        resp.setId(id);
        resp.setStatus(StatusEnum.CREATED);
        return ResponseEntity.status(HttpStatus.OK).body(resp);
    }
}
