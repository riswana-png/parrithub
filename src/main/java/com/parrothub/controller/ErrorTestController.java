package com.parrothub.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorTestController {

    @GetMapping("/error-test")
    public String testError() {
        throw new RuntimeException("This is a test Whitelabel error!");
    }
}
