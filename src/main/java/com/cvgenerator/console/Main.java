package com.cvgenerator.console;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.cvgenerator.model.Person;
import com.cvgenerator.model.Job;
import com.cvgenerator.model.Education;


public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = "", surname = "", city = "",phone="",email="";
        name = ask("Input your name:", name, scan);
        surname = ask("Input your surname:", surname, scan);
        city = ask("Input your city:", city, scan);
        phone = ask("Input your phone (ex. +371 20000000):",phone,scan);
        email = ask("Input your email (ex. Janis.berzins@gmail.com):",email,scan);
        ArrayList<String> skills = readSkills(scan);
        ArrayList<Job> jobs = readJobs(scan);
        ArrayList<Education> educations = readEducation(scan);
        Person person = new Person(name, surname, city, skills, jobs, phone, email,educations);
        System.out.println(person);
        saveToFile(person);
        System.out.println("Press Enter to exit");
        scan.nextLine();
        
    }

    public static String ask(String text, String ask, Scanner in) {
        while (ask.isEmpty()) {
            System.out.print(text);
            ask = in.nextLine();
        }
        return ask;
    }

    public static ArrayList<String> readSkills(Scanner in) {
        ArrayList<String> skills = new ArrayList<>();
        String skill = "";
        while (!skill.equalsIgnoreCase("stop")) {
            skill = ask("Input skill (stop to finish):", "", in);
            if (!skill.equalsIgnoreCase("stop")) {
                skills.add(skill);
            }
        }
        return skills;
    }
    public static ArrayList<Job> readJobs(Scanner scan) {
        String job = "";
        ArrayList<Job> jobs = new ArrayList<>();
        System.out.println("Input your experience:");
        while (!job.equalsIgnoreCase("stop")) {

            job = ask("Company (stop to finish):", "", scan);
            if (!job.equalsIgnoreCase("stop")) {

                String position = ask("Position:", "", scan);
                if (!position.equalsIgnoreCase("stop")) {

                    String year = ask("Year:", "", scan);
                    if (!year.equalsIgnoreCase("stop")) {
                        Job newjob = new Job(job, position, year);
                        jobs.add(newjob);
                    }
                }
            }
        }
        return jobs;
    }
 public static ArrayList<Education> readEducation(Scanner scan) {
        String UniversityName = "";
        ArrayList<Education> education = new ArrayList<>();
        System.out.println("Education:");
        while (!UniversityName.equalsIgnoreCase("stop")) {

            UniversityName = ask("University Name (stop to finish):", "", scan);
            if (!UniversityName.equalsIgnoreCase("stop")) {

                String faculty = ask("Faculty:", "", scan);
                if (!faculty.equalsIgnoreCase("stop")) {

                    String year = ask("Year:", "", scan);
                    if (!year.equalsIgnoreCase("stop")) {
                        Education newEducation = new Education(UniversityName, faculty, year);
                        education.add(newEducation);
                    }
                }
            }
        }
        return education;
    }
    public static void saveToFile( Person person){
        
        try {

            Files.writeString(Path.of("cv.txt"), person.toString());
            System.out.println("CV saved to cv.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
