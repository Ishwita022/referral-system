package com.task.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.entity.ReferralEntity;
import com.task.service.ReferralService;


@RestController
@RequestMapping("/referrals")
public class ReferralController {

	
	  @Autowired
	    private ReferralService referralService;

	    @PostMapping("/add")
	    public String addReferral(@RequestBody ReferralEntity referral){
	        return referralService.addReferral(referral);
	    }

	    @GetMapping("/all")
	    public List<ReferralEntity> getAllReferrals(){
	        return referralService.getAllReferrals();
	    }

	    @GetMapping("/{id}")
	    public ReferralEntity getReferral(@PathVariable Long id){
	        return referralService.getReferralById(id);
	    }
}
