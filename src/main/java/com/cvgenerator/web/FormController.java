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

    private ArrayList<Education> educations = new ArrayList<>();
    private ArrayList<Job> jobs = new ArrayList<>();

    @GetMapping("/")
    public String showForm() {
        return "form";
    }

    @GetMapping("/addEducation")
    public String recievePersonEducation(@RequestParam String university, @RequestParam String faculty, @RequestParam String educationStart, @RequestParam String educationEnd) {

        String educationPeriod = educationStart + " --- " + educationEnd;
        Education education = new Education(university, faculty, educationPeriod);
        educations.add(education);
        return "form";
    }

    @GetMapping("/addJob")
    public String recievePersonJob(@RequestParam String company, @RequestParam String role, @RequestParam String jobStart, @RequestParam String jobEnd) {

        String jobPeriod = jobStart + " --- " + jobEnd;
        Job job = new Job(company, role, jobPeriod);
        jobs.add(job);
        return "form";
    }

    @GetMapping("/create")
    public String recievePersonData(@RequestParam String name, @RequestParam String surname, @RequestParam String city, @RequestParam String phone, @RequestParam String email, @RequestParam  ArrayList<String> skills, Model model) {

         Person person = new Person(name,surname,city,skills,jobs,phone,email,educations);
         //System.out.println(person);
         System.out.println(jobs);
        model.addAttribute(person);
        return "cv";
    }

}