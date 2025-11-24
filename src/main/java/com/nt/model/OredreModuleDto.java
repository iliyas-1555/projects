package com.nt.model;

import java.util.List;

public class OredreModuleDto {

	private Long customerId;
	private List<String> title;
	public OredreModuleDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OredreModuleDto(Long customerId, List<String> title) {
		super();
		this.customerId = customerId;
		this.title = title;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public List<String> getTitle() {
		return title;
	}
	public void setTitle(List<String> title) {
		this.title = title;
	}
	
	
}
