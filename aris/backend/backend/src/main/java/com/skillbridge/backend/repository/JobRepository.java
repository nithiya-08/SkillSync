package com.skillbridge.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import com.skillbridge.backend.model.Job;

public interface JobRepository extends JpaRepository<Job, Integer> {

    @Query(value = """
        SELECT j.* FROM jobs j 
        WHERE j.skill_required = (SELECT w.skill FROM workers w WHERE w.id = :workerId) 
        AND j.location = (SELECT w.location FROM workers w WHERE w.id = :workerId)
        """, nativeQuery = true)
    List<Job> findMatchedJobsForWorker(@Param("workerId") int workerId);
}
