package com.skillbridge.repository;

import com.skillbridge.model.SkillTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SkillTestRepository extends JpaRepository<SkillTest, Long> {
    Optional<SkillTest> findByPassportIdAndSkill(String passportId, String skill);
    List<SkillTest> findByPassportIdOrderByUpdatedAtDesc(String passportId);
    List<SkillTest> findByPassportIdAndStatusOrderByCreatedAtDesc(String passportId, String status);
    Integer countByPassportIdAndSkillAndStatus(String passportId, String skill, String status);
}
