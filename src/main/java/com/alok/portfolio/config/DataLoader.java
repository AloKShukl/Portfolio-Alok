package com.alok.portfolio.config;

import com.alok.portfolio.entity.*;
import com.alok.portfolio.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final SkillRepository skillRepository;
    private final ExperienceRepository experienceRepository;
    private final EducationRepository educationRepository;
    private final ProjectRepository projectRepository;
    private final CertificateRepository certificateRepository;

    public DataLoader(SkillRepository skillRepository,
                       ExperienceRepository experienceRepository,
                       EducationRepository educationRepository,
                       ProjectRepository projectRepository,
                       CertificateRepository certificateRepository) {
        this.skillRepository = skillRepository;
        this.experienceRepository = experienceRepository;
        this.educationRepository = educationRepository;
        this.projectRepository = projectRepository;
        this.certificateRepository = certificateRepository;
    }

    @Override
    public void run(String... args) {
        if (skillRepository.count() == 0) {
            skillRepository.saveAll(List.of(
                    new Skill("Java", "Language", 90),
                    new Skill("J2EE", "Language", 85),
                    new Skill("JavaScript", "Language", 75),
                    new Skill("SQL", "Language", 80),
                    new Skill("Spring / Spring Boot", "Technology", 88),
                    new Skill("Hibernate", "Technology", 85),
                    new Skill("MVC Architecture", "Technology", 85),
                    new Skill("REST API", "Technology", 88),
                    new Skill("Microservices", "Technology", 70),
                    new Skill("System Design", "Technology", 65),
                    new Skill("MySQL", "Technology", 82),
                    new Skill("ReactJS", "Technology", 70),
                    new Skill("Git / GitHub", "Tool", 85),
                    new Skill("Maven", "Tool", 80),
                    new Skill("Postman", "Tool", 85),
                    new Skill("Eclipse / IntelliJ / VS Code", "Tool", 88)
            ));
        }

        if (experienceRepository.count() == 0) {
            experienceRepository.saveAll(List.of(
                    new Experience(
                            "Wipro",
                            "Gr. Noida",
                            "Java Developer - Internship",
                            "Jul 2025 - Oct 2025",
                            List.of(
                                    "Developed and maintained a full-stack web application using Java, J2EE, Spring Boot, Hibernate and MySQL.",
                                    "Implemented REST APIs, performed database design and CRUD operations, and built responsive UI components.",
                                    "Followed MVC architecture, fixed bugs, and collaborated with the team on industry best practices."
                            ),
                            "Java, J2EE, Spring, Hibernate, MySQL, HTML, CSS, JavaScript"
                    ),
                    new Experience(
                            "Aiprus Software",
                            "Gurugram",
                            "Java Developer - Internship",
                            "Mar 2024 - May 2024",
                            List.of(
                                    "Contributed to development and maintenance of the GRID OMS project while overseeing daily verification of MIS reports.",
                                    "Collaborated with team members to build full-stack web applications."
                            ),
                            "Java, J2EE, Spring, Spring Boot, Hibernate, MySQL, HTML, CSS, JavaScript, Swagger, ReactJS"
                    )
            ));
        }

        if (educationRepository.count() == 0) {
            educationRepository.saveAll(List.of(
                    new Education(
                            "M.C.A in Master of Computer Application",
                            "Gr. Noida",
                            "Aug 2024 - Jun 2026",
                            "Java, J2EE, Python, Object Oriented Programming, Databases, Mathematics, Data Structures and Algorithms, Operating Systems, Computer Networks, Machine Learning, Advanced Data Structures and Algorithms."
                    ),
                    new Education(
                            "B.C.A in Bachelor of Computer Application",
                            "Gurugram",
                            "Aug 2019 - Jun 2022",
                            "Core Java, HTML, CSS, .Net, Object Oriented Programming, Databases, Mathematics, Data Structures and Algorithms, Operating Systems, Computer Networks, Machine Learning, Project Work."
                    )
            ));
        }

        if (projectRepository.count() == 0) {
            projectRepository.saveAll(List.of(
                    new Project(
                            "Tours & Travels Booking Platform",
                            "A web-based travel booking platform where users can register, browse tour destinations, and book tickets online. Includes user login/registration, ticket booking and editing with admin approval, and complete booking management stored in MySQL, serving both travelers and administrators seamlessly.",
                            "Java, J2EE, Maven, Servlet, JSP, MySQL, HTML, CSS, JavaScript",
                            "https://github.com/AloKShukl"
                    ),
                    new Project(
                            "GRID OMS",
                            "Order management system built during the Aiprus Software internship. Contributed to full-stack development and daily MIS report verification workflows.",
                            "Java, J2EE, Spring, Spring Boot, Hibernate, MySQL, Swagger, ReactJS",
                            "https://github.com/AloKShukl"
                    )
            ));
        }

        if (certificateRepository.count() == 0) {
            certificateRepository.saveAll(List.of(
                    new Certificate(
                            "Wipro Certified Java Full Stack Training",
                            "Talent Next Program - Wipro, in collaboration with Galgotias University",
                            "Successfully completed the Wipro Certified Java Full Stack training under the Talent Next Program."
                    ),
                    new Certificate(
                            "Java Full-Stack Development Training",
                            "Ducat Institute, Gurugram",
                            "Hands-on training covering Core Java, Spring Boot, Hibernate, and frontend technologies. Built and deployed dynamic web applications with user-friendly interfaces."
                    )
            ));
        }
    }
}
