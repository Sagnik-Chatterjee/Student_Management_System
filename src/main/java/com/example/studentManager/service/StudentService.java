package com.example.studentManager.service;

import com.example.studentManager.model.School;
import com.example.studentManager.model.Student;
import com.example.studentManager.repository.SchoolRepo;
import com.example.studentManager.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepo repo;
    @Autowired
    private SchoolRepo repo2;

    public List<String> getAll() {
        List<School> temp= repo2.findAll();
        List<String> schools=new ArrayList<>();
        for(int i=0;i<temp.size();i++){
            String s=temp.get(i).getName();
            if(!schools.contains(s)){
                schools.add(s);
            }
        }
        return schools;
    }

    public Student addStudent(Student student) {
        List<Integer> marks=student.getMarks();
        int n=marks.size();
        int s=0;
        for(int i=0;i<n;i++){
            s=s+marks.get(i);
        }
        s=s/n;
        student.setTotalMarks(s);
        return repo.save(student);
    }

    public Student getByRoll(int id, String school) {
        List<Student> temp=repo.findAll();
        for(int i=0;i<temp.size();i++){
            int roll=temp.get(i).getRollno();
            String s=temp.get(i).getSchool();
            if(roll==id && s.equals(school) ){
                return temp.get(i);
            }
        }
        return  null;
    }


    public Student updateStudent(int id, Student student) {
        Student ex=repo.findById(id).orElse(null);
        ex.setName(student.getName());
        ex.setSubjects(student.getSubjects());
        ex.setMarks(student.getMarks());
        ex.setSchool(student.getSchool());
        ex.setStandard(student.getStandard());
        List<Integer> marks=student.getMarks();
        int n=marks.size();
        int s=0;
        for(int i=0;i<n;i++){
            s=s+marks.get(i);
        }
        s=s/n;
        ex.setTotalMarks(s);
        return repo.save(ex);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }

    public List<Student> getBySub(String subject, String school) {
        List<Student> std1=repo.findAll();
        List<Student> std=new ArrayList<Student>();
        int n=std1.size();
        for (int i=0;i<n;i++){
            String s=std1.get(i).getSchool();
            if(s.equals(school)) {
                List<String> sub = std1.get(i).getSubjects();
                if (sub.contains(subject)) {
                    std.add(std1.get(i));
                }
            }
        }
        return std;
    }

    public List<Student> getByMarks(int marks, String symbol, String school) {
        List<Student> std1=repo.findAll();
        List<Student> std=new ArrayList<Student>();
        int n=std1.size();
        for (int i=0;i<n;i++){
            int m=std1.get(i).getTotalMarks();
            String s=std1.get(i).getSchool();
            if(s.equals(school)) {
                if ((symbol.equals(">=") && m >= marks) || (symbol.equals("<") && m < marks)) {
                    std.add(std1.get(i));
                }
            }
        }
        return std;
    }

    public Student getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public School addSchool(School school) {
        return repo2.save(school);
    }

    public List<Student> getStds(String school) {
        List<Student>temp=repo.findAll();
        List<Student>temp2=new ArrayList<>();
        for(int i=0;i<temp.size();i++){
            if(temp.get(i).getSchool().equals(school)){
                temp2.add(temp.get(i));
            }
        }
        return temp2;
    }

}
