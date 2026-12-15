package org.example;
import java.util.ArrayList;

import javax.persistence.*;
import java.util.List;

@Entity 
@Table(name="lecturers")

public class Lecturer {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getEmail() {
        return email;
    }

    private String firstName;
    private String lastName;
    private String specialization;
    private String email;


    //each lecturer can have many courses:
    @OneToMany(mappedBy="lecturer")
    private List<Course> lecturerCourses=new ArrayList<Course>();

    public List<Course> getLecturerCourses() {
        return lecturerCourses;
    }

    public Lecturer(){

    }

    public Lecturer(String firstName,String lastName,String specialization,String email){
        this.firstName=firstName;
        this.lastName=lastName;
        this.specialization=specialization;
        this.email=email;
    }



}
