package com.alok.portfolio.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "certificates")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String issuer;

    @Column(length = 500)
    private String description;

    public Certificate() {}

    public Certificate(String title, String issuer, String description) {
        this.title = title;
        this.issuer = issuer;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIssuer() { return issuer; }
    public void setIssuer(String issuer) { this.issuer = issuer; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
