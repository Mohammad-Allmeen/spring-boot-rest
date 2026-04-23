package com.allmeen.spring_boot_rest.controller;

import com.allmeen.spring_boot_rest.model.JobPost;
import com.allmeen.spring_boot_rest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping("jobPosts")
   // @ResponseBody // this will return the JSON data or you can use RestController annotation in place of Controller
    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("jobPost/{postID}")  //method to get any specific data not all
    public JobPost getJob(@PathVariable("postID") int postID) { // path variable is used for dynamic access of the value by this any job based or ID can be accessed by user
        return service.getJob(postID);
    }

    @PostMapping("jobPosts") // method to send data from client to the server
    public JobPost addJob(@RequestBody JobPost jobPost){ // RequestBody means the server is requesting you to provide data to him therefore it accepts the data from you. This is the POST method where data is passed from client to the server for storage or adding
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @PutMapping("jobPost") // method to update data
    public JobPost updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postID}")
    public String deleteJob(@PathVariable int postID){
        service.deleteJob(postID);
        return "Deleted";
    }

    @GetMapping("jobPosts/keyword/{keyword}") // to search the data by any keyword
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword){
      return service.search(keyword);
    }

    @GetMapping("load")
    public String loadData(){
        service.load();
        return "success";
    }

}
