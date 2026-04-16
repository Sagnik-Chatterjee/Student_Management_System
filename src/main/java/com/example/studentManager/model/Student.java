package com.example.studentManager.model;

import jakarta.persistence.*;

import java.util.List;

@Entity

public class Student {
    public Student() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @ElementCollection
    private List<String> subjects;
    @ElementCollection
    private List<Integer> marks;
    private String school;
    private Integer standard;
    private Integer rollno;

    private Integer TotalMarks=0;


    public Student(Integer id, String name, List<String> subjects, List<Integer> marks, Integer standard, String school, Integer rollno) {
        this.id = id;
        this.name = name;
        this.subjects = subjects;
        this.marks = marks;
        this.standard = standard;
        this.school=school;
        this.rollno = rollno;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }

    public List<Integer> getMarks() {
        return marks;
    }

    public void setMarks(List<Integer> marks) {
        this.marks = marks;
    }

    public int getTotalMarks() {
        int n=marks.size();
        int c=0;
        for(int i=0;i<n;i++){
            c=c+marks.get(i);
        }
        c=c/n;
        TotalMarks=c;
        return TotalMarks;
    }

    public void setTotalMarks(int totalMarks) {
        TotalMarks = totalMarks;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public int getStandard() {
        return standard;
    }

    public void setStandard(Integer standard) {
        this.standard = standard;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(Integer rollno) {
        this.rollno = rollno;
    }
}
