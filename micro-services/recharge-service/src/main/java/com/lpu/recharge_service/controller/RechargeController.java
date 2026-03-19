package com.lpu.recharge_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.recharge_service.dto.RequestMsgDTO;
import com.lpu.recharge_service.service.RechargeService;

@RequestMapping("/recharge")
@RestController
public class RechargeController {

	@Autowired
	private RechargeService service;
	
//	@PostMapping("/sendMessage")
//	public String sendRequest(@RequestBody RequestMsgDTO message) {
//		return service.sendRequest(message);
//	}
	
	@PostMapping("/sendPayment/{amount}")
	public String sendPayment (@PathVariable String amount) {
		return service.sendPayment(amount);
	}
	
	//client(msg) -> controller(msg) -> service(msg) -> rabbitmq(msg) -> client(msg)
}