package com.cvgenerator.web;

import java.util.ArrayList;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cvgenerator.model.Person;

@Controller
public class FormController {

    @GetMapping("/")
    public String showForm() {
        return "form";
    }

    @GetMapping("/create")
    public String recieveData(@RequestParam String name, @RequestParam String surname,@RequestParam String city, @RequestParam String phone, @RequestParam String email,@RequestParam  ArrayList<String> skills) {
         Person person = new Person(name,surname,city,skills,new ArrayList<>(),phone,email,new ArrayList<>());
         System.out.println(person);
        return "form";
    }
}