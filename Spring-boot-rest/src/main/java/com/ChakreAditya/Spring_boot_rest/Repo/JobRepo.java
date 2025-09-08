package com.ChakreAditya.Spring_boot_rest.Repo;


import com.ChakreAditya.Spring_boot_rest.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer> {

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String PostProfile,String PostDesc);
}


//List<JobPost> jobs = new ArrayList<>(Arrays.asList(
//
//        new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
//                List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),
//
//
//        new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
//                List.of("HTML", "CSS", "JavaScript", "React")),
//
//
//        new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
//                List.of("Python", "Machine Learning", "Data Analysis")),
//
//
//        new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5,
//                List.of("Networking", "Cisco", "Routing", "Switching")),
//
//
//        new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
//                List.of("iOS Development", "Android Development", "Mobile App"))
//));
//
//
//public void addJob(JobPost jobpost){
//    jobs.add(jobpost);
//    System.out.println(jobs);
//}
//
//public List<JobPost> getAllJobs() {
//    System.out.println(jobs);
//    return jobs;
//}
//
//
//public JobPost getJob(int jobID) {
//    for(JobPost job:jobs) {
//        if (job.getPostId() == jobID) {
//            return job;
//        }
//    }
//    return null;
//}
//
//public void updateJob(JobPost jobpost) {
//    for(JobPost job : jobs){
//        if(jobpost.getPostId() == job.getPostId()){
//            job.setPostProfile(jobpost.getPostProfile());
//            job.setPostDesc(jobpost.getPostDesc());
//            job.setReqExperience(jobpost.getReqExperience());
//            job.setPostTechStack(jobpost.getPostTechStack());
//        }
//    }
//}
//
//public void deleteJob(int jobID) {
//    for(JobPost job:jobs){
//        if(jobID == job.getPostId()){
//            jobs.remove(job);
//        }
//    }
//}