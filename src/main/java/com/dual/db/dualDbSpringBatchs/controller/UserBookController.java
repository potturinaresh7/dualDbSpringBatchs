package com.dual.db.dualDbSpringBatchs.controller;

import com.dual.db.dualDbSpringBatchs.db1.repositories.UserRepository;
import com.dual.db.dualDbSpringBatchs.db2.repositories.BookRepository;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;

import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/batch")
public class UserBookController
{
/*    @Autowired
    UserRepository userRepository;
    @Autowired
    BookRepository bookRepository;

    public UserBookController(JobLauncher jobLauncher, Job job) {
        this.jobLauncher = jobLauncher;
        this.job = job;
    }*/


    @GetMapping("/api/dataSync")
    public String sendDataToDBs()
    {
        /*userRepository.saveAll(Stream.of(new UserEntity("Naresh","Active"),
                        new UserEntity("Kumar","InActive"))
                        .collect(Collectors.toList()));
        bookRepository.saveAll(Stream.of(new BookEntity("Bible","RevivalBook"),
                new BookEntity("Songs","PraiseGod")
                ).collect(Collectors.toList()));*/
     return "Successfully Added Records";
    }

/*    @GetMapping("/api/getUserLists")
    public List<UserEntity> getUsers()
    {
        return userRepository.findAll();
    }

    @GetMapping("/api/getBookLists")
    public List<BookEntity> getBooks()
    {
        return bookRepository.findAll();
    }*/


    // BATCH REST Api's
    private final JobLauncher jobLauncher;
    private final Job job;

    public UserBookController(JobLauncher jobLauncher,
                         @Qualifier("userMigrationJob") Job job) {
        this.jobLauncher = jobLauncher;
        this.job = job;
    }

    @GetMapping("/run")
    public String runJob() throws Exception {
        jobLauncher.run(job,
                new JobParametersBuilder()
                        .addLong("time", System.currentTimeMillis())
                        .toJobParameters());
        return "Batch Job Started";
    }
}
