package com.ChakreAditya.Spring_boot_rest;

import com.ChakreAditya.Spring_boot_rest.Service.JobService;
import com.ChakreAditya.Spring_boot_rest.model.JobPost;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping("jobPost")
    @ResponseBody
    public List<JobPost> getAllJobs(){
        return service.getAllJob();
    }

    @GetMapping("jobPost/{jobID}")
    public JobPost getJob(@PathVariable int jobID){
        return service.getJob(jobID);
    }

//    @PostMapping("jobPost")
//    public void addJob(@RequestBody JobPost jobpost){
//        service.addJob(jobpost);
//    }

    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobpost){
        service.updateJob(jobpost);
        service.getJob(jobpost.getPostId());
        return jobpost;
    }

    @DeleteMapping("jobPost/{jobID}")
    public  String deleteJob(@PathVariable int jobID){
        service.deleteJob(jobID);
        return "Deleted";
    }
    @GetMapping("load")
    public void loadData(){
        service.loadData();
    }

    @GetMapping("jobPost/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword) {
        return service.search(keyword);
    }
}
