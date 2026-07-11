package com.alok.portfolio.controller;

import com.alok.portfolio.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PortfolioController {

    private final SkillRepository skillRepository;
    private final ExperienceRepository experienceRepository;
    private final EducationRepository educationRepository;
    private final ProjectRepository projectRepository;
    private final CertificateRepository certificateRepository;

    public PortfolioController(SkillRepository skillRepository,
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

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("skills", skillRepository.findAll());
        model.addAttribute("experiences", experienceRepository.findAll());
        model.addAttribute("educations", educationRepository.findAll());
        model.addAttribute("projects", projectRepository.findAll());
        model.addAttribute("certificates", certificateRepository.findAll());
        return "index";
    }
}
