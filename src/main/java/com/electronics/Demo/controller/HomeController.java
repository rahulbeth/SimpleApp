package com.electronics.Demo.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController   //@Controller --> we can use the controller to it works in the place of the @RestController
public class HomeController {

    @RequestMapping("/")        //we can access the about page through localhost:8080/
    @ResponseBody
    public String greeting(){
        return "Welcome to my Application";
    }

    @RequestMapping("/about")   //we can access the about page through localhost:8080/about
    public String about(){
        return "This is the about page";
    }
}
