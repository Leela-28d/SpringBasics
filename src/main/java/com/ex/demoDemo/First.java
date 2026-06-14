package com.ex.demoDemo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class First {
    @GetMapping("/hello")

    public String sayHello(){
        String str="This is my first Spring work...!";
        return str;
    }

    @GetMapping("/hitoall")

    public String hitoall(){
        return "Hii everyone";
    }

    @GetMapping("/name")
    public String Name(){
        return "My name is Leela..!";
    }

    @GetMapping("/address")
    public String address(){
        return "123/C, Kamarajar street, RKK Nagar, Cbe";
    }

    @GetMapping("/color")

    public String favColor(){
        String col="Yellow..!!";
        return "My Favourite color is "+col;
    }


}
