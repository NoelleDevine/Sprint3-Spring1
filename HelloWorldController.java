package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;




@Controller
public class HelloWorldController {
    @GetMapping("")  //website with no / 
    @ResponseBody
    public String helloWorld(){
        return "Hello, Class";
    }

    @GetMapping("/joke")
    @ResponseBody
    public String myjoke(){
        return "Why was the turkey arrested? For 'fowl' play";
    }
    
    @GetMapping("/library")
    @ResponseBody
    public String myLibraries(){
        return "Junit, Mockito, AssertJ";
    }
    
    
    
}
