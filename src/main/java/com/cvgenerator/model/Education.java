package com.cvgenerator.model;

public class Education {
    private String universityName;
    private String faculty;
    private String year;

    public Education(String UniversityName, String Faculty, String year) {
        this.universityName = UniversityName;
        this.faculty = Faculty;
        this.year = year;
    }

    public String getUniversityName() {return universityName;}
    public String getFaculty() {return faculty;}
    public String getYear() {return year;}

    @Override
    public String toString() {
        String text = universityName + ", " + faculty + " (" + year + ")";
        return text;
    }
}
