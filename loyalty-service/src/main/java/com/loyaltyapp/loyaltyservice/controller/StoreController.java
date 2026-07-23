package com.loyaltyapp.loyaltyservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/loyalty/v1/stores")
public class StoreController {
    @GetMapping("/test")
    public String getMethodName() {
        return "StoreController is working!";
    }
}
