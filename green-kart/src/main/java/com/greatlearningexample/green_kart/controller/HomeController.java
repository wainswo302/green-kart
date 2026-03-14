package com.greatlearningexample.green_kart.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public @ResponseBody String welcome(){
        return "Hi, Welcome to the video!";
    }

}
