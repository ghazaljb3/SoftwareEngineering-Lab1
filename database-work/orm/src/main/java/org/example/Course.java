package org.example;
import java.util.ArrayList;

import javax.persistence.*;
import java.util.List;

@Entity 
@Table(name="courses")

public class Course {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    private String name;
    private int courseCode;
    private int credits;
    //new variable for the students in each course
    @ManyToMany(mappedBy="studentCourses")
    private List<Student> courseStudents=new ArrayList<Student>();

    //each course can have many classes
    //each class can have just one course
    @OneToMany(mappedBy="course")
    private List<Class> courseClasses=new ArrayList<Class>();

    public List<Class> getCourseClasses() {
        return courseClasses;
    }

    //each course have one lecturer, so lecturer1 -> manyCourses
    //from lecturer to course 1->many
    //from course to lecturer many->1
    //so we will use ManyToOne
    @ManyToOne(optional=false) //optional=false means that it is not allowed to be empty
    @JoinColumn(name="lecturer_id",nullable=false)
    private Lecturer lecturer;

    public Lecturer getLecturer() {
        return lecturer;
    }

    public List<Student> getCourseStudents() {
        return courseStudents;
    }

    public Course(){

    }

    public Course(String name,int courseCode,int credits,Lecturer lecturer){
        this.name=name;
        this.courseCode=courseCode;
        this.credits=credits;
        this.lecturer=lecturer;
    }



}
