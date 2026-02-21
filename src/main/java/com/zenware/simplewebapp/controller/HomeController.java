package com.zenware.simplewebapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // One way o return only data is using An api which returns data from server to client (Representational State Transfer)
@Controller
public class HomeController {

    @RequestMapping("/") // when the user request "/" the server will return this data
    // @ResponseBody // Another way of returning the Layout + Data
    public String greet(){
        return "We are Team ZenWare."; // Using this only, we can not return the webpage. Instead, the server request a file from us.
                                       // Because the server is sending and Layout and data using files. (here, we are programming the server side)
    }

    @RequestMapping("/about")
    public String about(){
        return "We share knowledge across the world.";
    }

}
