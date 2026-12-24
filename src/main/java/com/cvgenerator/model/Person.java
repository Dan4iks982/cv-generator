package com.cvgenerator.model;

import java.util.ArrayList;

public class Person {
    private String name;
    private String surname;
    private String city;
    private ArrayList<String> skills;
    private ArrayList<Job> jobs;
    private ArrayList<Education> educations;
    private String phone;
    private String email;
    

    public Person(String name, String surname, String city, ArrayList<String> skills, ArrayList<Job> jobs, String phone, String email,ArrayList<Education> educations) {
        this.name = name;
        this.surname = surname;
        this.city = city;
        this.skills = skills;
        this.jobs=jobs;
        this.phone=phone;
        this.email=email;
        this.educations=educations;
    }
    public String getName(){return name;}
    public String getSurname(){return surname;}
    public String getCity(){return city;}
    public String getPhone(){return phone;}
    public String getEmail(){return email;}
    public ArrayList<String> getSkills(){return skills;}
    public ArrayList<Job> getJobs(){return jobs;}
    public ArrayList<Education> getEducations(){return educations;}

    @Override
    public String toString() {
        String text = name + " " + surname + ", " + city+ "\n"+phone +" | " + email;
        if (!skills.isEmpty()) {
            text += "\n\nSkills:";
            for (String skill : skills) {
                text += "\n- " + skill;
            }
        }
        if (!jobs.isEmpty()) {
            text += "\n\nExperience:";
            for (Job job : jobs) {
                text += "\n- " + job;
            }
        }
        if(!educations.isEmpty()){
            text+="\n\nEducation:";
            for(Education education: educations){
                 text += "\n- " + education;
            }
        }
        return text;
    }
}
