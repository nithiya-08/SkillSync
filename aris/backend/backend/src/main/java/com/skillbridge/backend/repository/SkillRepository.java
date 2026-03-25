package com.skillbridge.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.skillbridge.backend.model.Skill;

public interface SkillRepository extends JpaRepository<Skill, Integer> {
    List<Skill> findByWorkerId(int workerId);
}
