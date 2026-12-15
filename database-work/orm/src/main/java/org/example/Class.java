package org.example;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity 
@Table(name="classes")

public class Class {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    public int getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public int getDuration() {
        return duration;
    }

    public String getClassroom() {
        return classroom;
    }

    private LocalDateTime date;
    private int duration;
    private String classroom;
    //each course can have many classes
    //each class can have just one course
    @ManyToOne(optional=false) //optional=false means that it is not allowed to be empty
    @JoinColumn(name="course_id",nullable=false)
    private Course course;

    public Course getCourse() {
        return course;
    }

    public Class(){

    }

    public Class(LocalDateTime date,int duration,String classroom,Course course){
        this.date=date;
        this.duration=duration;
        this.classroom=classroom;
        this.course=course;
    }



}
