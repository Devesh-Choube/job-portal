package com.example.SpringRest.Controller;


import com.example.SpringRest.Model.JobPost;
import com.example.SpringRest.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {
    @Autowired
    JobService jobService;
    @GetMapping("jobPosts")
    public List<JobPost> getAllJobs() {
        return jobService.getJobs();
    }
   @GetMapping("jobPosts/{id}")
    public JobPost getJobById(@PathVariable int id) {
        return jobService.getJob(id);

   }
   @PostMapping("jobPosts")
    public JobPost addJob(@RequestBody JobPost jobPost) {
        jobService.addJob(jobPost);
        return jobService.getJob(jobPost.getPostId());
   }
   @PutMapping("jobPosts")
    public JobPost updateJob(@RequestBody JobPost jobpost){
        jobService.updateJob(jobpost);
        return jobService.getJob(jobpost.getPostId());
   }
   @DeleteMapping("jobPosts/{postId}")
    public String deleteJob(@PathVariable int postId) {
        jobService.deleteJob(postId);
        return "deleted";
   }
   @GetMapping("load")
   public String load()
   {
       jobService.load();
       return "success";
   }
    @GetMapping(
            value = "jobPosts/keyword/{keyword}",
            produces = "application/json"
    )
    public List<JobPost> getJobsByKeyword(@PathVariable String keyword) {
       return jobService.search(keyword);
   }

}
