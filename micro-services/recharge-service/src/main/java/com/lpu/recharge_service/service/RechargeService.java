package com.lpu.recharge_service.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.lpu.recharge_service.config.RabbitConfig;
import com.lpu.recharge_service.dto.RequestMsgDTO;

@Service
public class RechargeService {
 
	private final RabbitTemplate rabbitTemplate;

	public RechargeService(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}
	
//	public String sendRequest(RequestMsgDTO message) {
//		rabbitTemplate.convertAndSend(RabbitConfig.DLQ_Exchange, RabbitConfig.DLQ_Key, message);
//		return "Request sent to DLQ Queue";
//	}
	
	public String sendPayment(String amount) {
		rabbitTemplate.convertAndSend(RabbitConfig.Exchange_Name, RabbitConfig.Payment_Key, amount);
		return "Payment Request sent to Queue";
	}
	
}
