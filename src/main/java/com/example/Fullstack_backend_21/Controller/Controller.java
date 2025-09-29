package com.example.Fullstack_backend_21.Controller;


import com.example.Fullstack_backend_21.Services.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
    public Services services;


    @PostMapping("/apply")
    public String getdatas(@RequestParam("Name")String Name,
                           @RequestParam("Email")String Email,
                           @RequestParam("Position")String Position,
                           @RequestParam("Message")String Message)
    {
        services.givedatas(Name,Email,Position,Message);
        return Name+" Your Application was send succesfully";
    }



    @PostMapping("/message")
    public String getmessage(@RequestParam("Name") String Name,
                             @RequestParam("Email") String Email,
                             @RequestParam("Message") String Message )
    {
        services.givemessage(Name,Email,Message);
        return Name+" Your message has been sent successfully";

    }











}
