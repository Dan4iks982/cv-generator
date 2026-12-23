package learning;

import java.util.ArrayList;

public class Person {
    private String name;
    private String surname;
    private String city;
    private ArrayList<String> skills;
    private ArrayList<Job> jobs;

    public Person(String name, String surname, String city, ArrayList<String> skills, ArrayList<Job> jobs) {
        this.name = name;
        this.surname = surname;
        this.city = city;
        this.skills = skills;
        this.jobs=jobs;
    }

    @Override
    public String toString() {
        String text = name + " " + surname + ", " + city;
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
