package com.example.gcpdemo;

public class Message {
	
	String pubMessage;
	String messageFrom;
	
	public String getMessageTo() {
		return messageTo;
	}

	public void setMessageTo(String messageTo) {
		this.messageTo = messageTo;
	}

	String messageTo;

	public String getMessageFrom() {
		return messageFrom;
	}

	public void setMessageFrom(String messageFrom) {
		this.messageFrom = messageFrom;
	}

	public String getPubMessage() {
		return pubMessage;
	}

	public void setPubMessage(String pubMessage) {
		this.pubMessage = pubMessage;
	}

}
