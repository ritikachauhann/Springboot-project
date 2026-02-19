package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.entity.JobApplication;
import com.jobportal.entity.User;
import com.jobportal.service.JobService;
import com.jobportal.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private JobService jobService;

    @Autowired
    private JobApplicationService jobApplicationService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session, @RequestParam(required = false) String search) {
        User user = (User) session.getAttribute("user");
        
        List<Job> jobs;
        if (search != null && !search.trim().isEmpty()) {
            jobs = jobService.searchJobs(search);
        } else {
            jobs = jobService.getAllJobs();
        }
        
        List<JobApplication> myApplications = jobApplicationService.getApplicationsByApplicant(user);
        
        model.addAttribute("jobs", jobs);
        model.addAttribute("myApplications", myApplications);
        model.addAttribute("user", user);
        model.addAttribute("search", search);
        
        return "employee-dashboard";
    }

    @GetMapping("/job/{id}")
    public String jobDetails(@PathVariable Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        Job job = jobService.getJobById(id);
        
        if (job == null) {
            return "redirect:/employee/dashboard";
        }

        boolean alreadyApplied = jobApplicationService.hasUserAppliedForJob(job, user);
        
        model.addAttribute("job", job);
        model.addAttribute("alreadyApplied", alreadyApplied);
        model.addAttribute("user", user);
        
        return "job-details";
    }

    @PostMapping("/apply/{jobId}")
    public String applyForJob(@PathVariable Long jobId, 
                             @RequestParam String coverLetter,
                             HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        Job job = jobService.getJobById(jobId);
        
        if (job == null) {
            return "redirect:/employee/dashboard";
        }

        try {
            jobApplicationService.applyForJob(job, user, coverLetter);
            model.addAttribute("success", "Application submitted successfully!");
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
        }

        return jobDetails(jobId, model, session);
    }
}