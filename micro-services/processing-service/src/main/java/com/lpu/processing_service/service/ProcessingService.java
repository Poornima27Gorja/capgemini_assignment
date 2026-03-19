package com.lpu.processing_service.service;

import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.lpu.processing_service.config.RabbitConfig;
import com.lpu.processing_service.dto.RequestMsgDTO;

@Service
public class ProcessingService {

	@RabbitListener(queues = RabbitConfig.Recharge_Queue)
	public void receiveMessage(RequestMsgDTO message) {
		System.out.println("Recharge Message Received for " + message.getMobileNumber());
	}
	
	@RabbitListener(queues = RabbitConfig.Payment_Queue)
	public void receivePaymentMessage(String message) {
		System.out.println("Payment processing with amount : " + message);
		
		if(message.equalsIgnoreCase("100")) {
			throw new AmqpRejectAndDontRequeueException("Amount is not valid enter 100");
		}
		
		System.out.println("Payment done with amount : " + message);
	}
	
}
