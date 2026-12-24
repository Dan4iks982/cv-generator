package com.cvgenerator.model;

public class Job {
    private String name;
    private String position;
    private String time;

    public Job(String name, String position, String time){
        this.name = name;
        this.position = position;
        this.time = time;
    }

    public String getName() {return name;}
    public String getPosition() {return position;}
    public String getTime() {return time;}

    @Override
    public String toString() {
        String text = name + ", " + position + " (" + time+")";
        return text;
    }
}
