package learning;

import java.util.ArrayList;

public class Person {
    private String name;
    private String surname;
    private String city;
    private ArrayList<String> skills;
    private ArrayList<Job> jobs;
    private String phone;
    private String email;

    public Person(String name, String surname, String city, ArrayList<String> skills, ArrayList<Job> jobs, String phone, String email) {
        this.name = name;
        this.surname = surname;
        this.city = city;
        this.skills = skills;
        this.jobs=jobs;
        this.phone=phone;
        this.email=email;
    }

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
        return text;
    }
}
