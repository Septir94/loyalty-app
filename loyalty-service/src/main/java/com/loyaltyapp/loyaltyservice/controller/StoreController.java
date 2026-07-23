package com.loyaltyapp.loyaltyservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/v1/stores")
public class StoreController {
    @GetMapping("/test")
    public String getMethodName() {
        return "StoreController is working!";
    }
    
}
