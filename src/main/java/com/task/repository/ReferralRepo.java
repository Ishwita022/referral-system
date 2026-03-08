package com.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.entity.ReferralEntity;

public interface ReferralRepo extends JpaRepository<ReferralEntity, Long> {
	 boolean existsByCandidateEmailAndCompanyId(String candidateEmail, Long companyId);

}
