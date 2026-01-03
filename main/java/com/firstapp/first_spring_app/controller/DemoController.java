package com.firstapp.first_spring_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/*@Controller
@ResponseBody*/
@RestController
@RequestMapping("/DEMO")
public class DemoController {
    @GetMapping("DemoAPI1")
    public String getDemo1(){
        System.out.println("Demo1API");
        return "FIrts DEMOAPI-1";
    }
    @GetMapping
    public void getDemo2(){
        System.out.println("DemoApi2");
    }
}

