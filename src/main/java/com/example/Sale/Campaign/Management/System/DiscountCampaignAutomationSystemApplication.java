package com.example.Discount.Campaign.Automation.System;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DiscountCampaignAutomationSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiscountCampaignAutomationSystemApplication.class, args);
	}

}
