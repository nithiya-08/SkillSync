package com.skillbridge.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.skillbridge.backend.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    List<Application> findByWorkerId(int workerId);
}