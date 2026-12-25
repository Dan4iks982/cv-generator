package com.cvgenerator.web;

import java.util.ArrayList;
import org.springframework.ui.Model;

import com.cvgenerator.model.Education;
import com.cvgenerator.model.Job;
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
    public String recieveData(@RequestParam String name, @RequestParam String surname, @RequestParam String city,
            @RequestParam String phone, @RequestParam String email, @RequestParam ArrayList<String> skills,
            @RequestParam String university, @RequestParam String faculty, @RequestParam String educationStart,
            @RequestParam String educationEnd, @RequestParam String company, @RequestParam String role,
            @RequestParam String jobStart, @RequestParam String jobEnd, Model model) {

        String jobPeriod = jobStart + " --- " + jobEnd;
        Job job = new Job(company, role, jobPeriod);
        ArrayList<Job> jobs = new ArrayList<>();
        jobs.add(job);

        String educationPeriod = educationStart + " --- " + educationEnd;
        Education education = new Education(university, faculty, educationPeriod);
        ArrayList<Education> educations = new ArrayList<>();
        educations.add(education);

        
        if (name.isBlank()) {
            model.addAttribute("error", "Write your name!");
            return "form";
        }
        Person person = new Person(name, surname, city, skills, jobs, phone, email, educations);
        System.out.println(person);
        model.addAttribute(person);
        return "cv";
    }

}