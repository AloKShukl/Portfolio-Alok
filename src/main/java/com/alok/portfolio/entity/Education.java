package com.alok.portfolio.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "education")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String degree;
    private String location;
    private String duration;

    @Column(length = 1000)
    private String coursework;

    public Education() {}

    public Education(String degree, String location, String duration, String coursework) {
        this.degree = degree;
        this.location = location;
        this.duration = duration;
        this.coursework = coursework;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getCoursework() { return coursework; }
    public void setCoursework(String coursework) { this.coursework = coursework; }
}
