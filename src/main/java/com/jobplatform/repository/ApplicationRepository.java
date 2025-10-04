package com.jobplatform.repository;

import com.jobplatform.entity.Application;
import com.jobplatform.entity.Job;
import com.jobplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByEmployee(User employee);
    List<Application> findByJob(Job job);
    Optional<Application> findByJobAndEmployee(Job job, User employee);
    boolean existsByJobAndEmployee(Job job, User employee);
}
