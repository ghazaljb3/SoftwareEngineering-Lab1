package org.example;
import javax.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity 
@Table(name="students")

public class Student {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    public int getId() {
        return id;
    }

    public int getStudentNumber() {
        return studentNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    private int studentNumber;
    private String firstName;
    private String lastName;
    private String email;
    //new variable for the courses that the student is register in:
    @ManyToMany 
    @JoinTable(name="student_courses",joinColumns=@JoinColumn(name="student_id"),inverseJoinColumns=@JoinColumn(name="course_id"))
    private List<Course> studentCourses=new ArrayList<Course>();

    public List<Course> getStudentCourses() {
        return studentCourses;
    }

    public Student(){

    }

    public Student(int studentNumber,String firstName,String lastName,String email){
        this.studentNumber=studentNumber;
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
    }

    


    
    
}
