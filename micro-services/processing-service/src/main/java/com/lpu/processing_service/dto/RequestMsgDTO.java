package com.lpu.processing_service.dto;

public class RequestMsgDTO {

	private String mobileNumber;
	private double amount;
	private String operator;
	
	public RequestMsgDTO() {
	
	}

	public RequestMsgDTO(String mobileNumber, double amount, String operator) {
		this.mobileNumber = mobileNumber;
		this.amount = amount;
		this.operator = operator;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}
	
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	
	public double getAmount() {
		return amount;
	}
	
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	public String getOperator() {
		return operator;
	}
	
	public void setOperator(String operator) {
		this.operator = operator;
	}
}
