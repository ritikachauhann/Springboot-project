package com.jobportal.service;

import com.jobportal.entity.Job;
import com.jobportal.entity.JobApplication;
import com.jobportal.entity.User;
import com.jobportal.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    public List<JobApplication> getApplicationsByApplicant(User applicant) {
        return jobApplicationRepository.findByApplicant(applicant);
    }

    public List<JobApplication> getApplicationsByEmployer(User employer) {
        return jobApplicationRepository.findByJobEmployer(employer);
    }

    public JobApplication applyForJob(Job job, User applicant, String coverLetter) {
        if (jobApplicationRepository.existsByJobAndApplicant(job, applicant)) {
            throw new RuntimeException("You have already applied for this job!");
        }

        JobApplication application = new JobApplication();
        application.setJob(job);
        application.setApplicant(applicant);
        application.setCoverLetter(coverLetter);
        
        return jobApplicationRepository.save(application);
    }

    public boolean hasUserAppliedForJob(Job job, User applicant) {
        return jobApplicationRepository.existsByJobAndApplicant(job, applicant);
    }

    public void updateApplicationStatus(Long applicationId, JobApplication.ApplicationStatus status) {
        JobApplication application = jobApplicationRepository.findById(applicationId).orElse(null);
        if (application != null) {
            application.setStatus(status);
            jobApplicationRepository.save(application);
        }
    }
}