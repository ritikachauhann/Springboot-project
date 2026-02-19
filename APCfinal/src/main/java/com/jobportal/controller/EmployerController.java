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
@RequestMapping("/employer")
public class EmployerController {

    @Autowired
    private JobService jobService;

    @Autowired
    private JobApplicationService jobApplicationService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        List<Job> myJobs = jobService.getJobsByEmployer(user);
        List<JobApplication> applications = jobApplicationService.getApplicationsByEmployer(user);
        
        model.addAttribute("myJobs", myJobs);
        model.addAttribute("applications", applications);
        model.addAttribute("user", user);
        
        return "employer-dashboard";
    }

    @GetMapping("/post-job")
    public String showPostJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "post-job";
    }

    @PostMapping("/post-job")
    public String postJob(@ModelAttribute Job job, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        job.setEmployer(user);
        
        try {
            jobService.saveJob(job);
            model.addAttribute("success", "Job posted successfully!");
            return "redirect:/employer/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", "Error posting job: " + e.getMessage());
            return "post-job";
        }
    }

    @PostMapping("/application/{id}/accept")
    public String acceptApplication(@PathVariable Long id) {
        jobApplicationService.updateApplicationStatus(id, JobApplication.ApplicationStatus.ACCEPTED);
        return "redirect:/employer/dashboard";
    }

    @PostMapping("/application/{id}/reject")
    public String rejectApplication(@PathVariable Long id) {
        jobApplicationService.updateApplicationStatus(id, JobApplication.ApplicationStatus.REJECTED);
        return "redirect:/employer/dashboard";
    }
}