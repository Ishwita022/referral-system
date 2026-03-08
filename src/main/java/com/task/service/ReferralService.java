package com.task.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.task.entity.ReferralEntity;
import com.task.repository.ReferralRepo;
@Service
public class ReferralService {
	 @Autowired 
	    private ReferralRepo referralRepository;

	    public String addReferral(ReferralEntity referral) {

	        boolean exists = referralRepository
	                .existsByCandidateEmailAndCompanyId(
	                        referral.getCandidateEmail(),
	                        referral.getCompanyId());

	        if(exists){
	            return "Candidate already referred to this company";
	        }

	        referralRepository.save(referral);

	        return "Referral added successfully";
	    }

	    public List<ReferralEntity> getAllReferrals(){
	        return referralRepository.findAll();
	    }

	    public ReferralEntity getReferralById(Long id){
	        return referralRepository.findById(id).orElse(null);
	    }
}
