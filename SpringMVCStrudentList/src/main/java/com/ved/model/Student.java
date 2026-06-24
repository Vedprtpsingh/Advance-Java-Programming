package com.ved.model;

public class Student {
    private String rn;
    private String sname;
    private String course;

    public Student() {
    }

    public Student(String rn, String sname, String course) {
        this.rn = rn;
        this.sname = sname;
        this.course = course;
    }

    public String getRn() {
        return rn;
    }

    public void setRn(String rn) {
        this.rn = rn;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}