package com.example.Student.Entity;


public class Marks {
    private String id;
    private String Subject;
    private String Marks;

    public Marks(String id, String subject, String marks) {
        this.id = id;
        Subject = subject;
        Marks = marks;
    }

    public Marks() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    public String getMarks() {
        return Marks;
    }

    public void setMarks(String marks) {
        Marks = marks;
    }
}
