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

    private String saveForm(String name, String surname, String city, String phone, String email,
            String skills, String university, String faculty,
            String company, String role, String jobStart, String jobEnd, String educationStart, String educationEnd,
            Model model) {
        model.addAttribute("nameMemory", name);
        model.addAttribute("surnameMemory", surname);
        model.addAttribute("cityMemory", city);
        model.addAttribute("phoneMemory", phone);
        model.addAttribute("emailMemory", email);
        model.addAttribute("skillsMemory", skills);
        model.addAttribute("universityMemory", university);
        model.addAttribute("facultyMemory", faculty);
        model.addAttribute("companyMemory", company);
        model.addAttribute("roleMemory", role);
        model.addAttribute("jobStartMemory", jobStart);
        model.addAttribute("jobEndMemory", jobEnd);
        model.addAttribute("eduStartMemory", educationStart);
        model.addAttribute("eduEndMemory", educationEnd);

        return "form";
    }

    @GetMapping("/")
    public String showForm() {
        return "form";
    }

    @GetMapping("/addEducation")
    public String recievePersonEducation(@RequestParam String university, @RequestParam String faculty,
            @RequestParam String educationStart, @RequestParam String educationEnd, Model model,
            @RequestParam String name, @RequestParam String surname, @RequestParam String city,
            @RequestParam String phone, @RequestParam String email, @RequestParam String skills,
            @RequestParam String company, @RequestParam String role, @RequestParam String jobStart,
            @RequestParam String jobEnd) {
        String educationPeriod = educationStart + " --- " + educationEnd;
        saveForm(name, surname, city, phone, email, skills, university, faculty, company, role, jobStart, jobEnd,
                educationStart, educationEnd, model);
        Education education = new Education(university, faculty, educationPeriod);
        educations.add(education);

        return "form";
    }

    @GetMapping("/addJob")
    public String recievePersonJob(
            @RequestParam String jobStart, @RequestParam String jobEnd, @RequestParam String university,
            @RequestParam String faculty,
            @RequestParam String educationStart, @RequestParam String educationEnd, Model model,
            @RequestParam String name, @RequestParam String surname, @RequestParam String city,
            @RequestParam String phone, @RequestParam String email, @RequestParam String skills,
            @RequestParam String company, @RequestParam String role) {

        String jobPeriod = jobStart + " --- " + jobEnd;

        saveForm(name, surname, city, phone, email, skills, university, faculty, company, role, jobStart, jobEnd,
                educationStart, educationEnd, model);

        Job job = new Job(company, role, jobPeriod);
        jobs.add(job);
        return "form";
    }

    @GetMapping("/create")
    public String recievePersonData(@RequestParam String jobStart, @RequestParam String jobEnd,
            @RequestParam String university,
            @RequestParam String faculty,
            @RequestParam String educationStart, @RequestParam String educationEnd, Model model,
            @RequestParam String name, @RequestParam String surname, @RequestParam String city,
            @RequestParam String phone, @RequestParam String email, @RequestParam String skills,
            @RequestParam String company, @RequestParam String role) {

        saveForm(name, surname, city, phone, email, skills, university, faculty, company, role, jobStart, jobEnd,
                educationStart, educationEnd, model);
        boolean hasErorr = false;
        if (name.isBlank()) {
            model.addAttribute("nameError", "Dont leave name field empty!");
            hasErorr = true;
        }
        if (surname.isBlank()) {
            model.addAttribute("surnameError", "Dont leave surname field empty!");
            hasErorr = true;
        }
        if (city.isBlank()) {
            model.addAttribute("cityError", "Dont leave city field empty!");
            hasErorr = true;
        }
        phone = phone.replace(" ", "");
        if (!phone.matches("\\+[1-9][0-9]{2}[0-9]{5,12}")) {
            model.addAttribute("phoneError", "Write your phone number correctly(ex. +371 20000000)!");
            hasErorr = true;
        }
        if (!email.matches(".{1,64}@.{4,40}")) {
            model.addAttribute("emailError", "Write your email correclty!");
            hasErorr = true;
        }
        if (hasErorr) {
            return "form";
        } else {
            ArrayList<String> skillArrayList = new ArrayList<>();
            for (String part : skills.split(",")) {
                skillArrayList.add(part.trim());
            }
            Person person = new Person(name, surname, city, skillArrayList, jobs, phone, email, educations);
            // System.out.println(person);
            System.out.println(jobs);
            model.addAttribute(person);

            return "cv";

        }

    }

}