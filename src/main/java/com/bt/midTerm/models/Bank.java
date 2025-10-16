package com.bt.midTerm.models;

import org.springframework.data.annotation.Id;

public class Bank {

	@Id
	private String id;
	private String name;
	private String amount;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public Bank(String id, String name, String amount) {
		super();
		this.id = id;
		this.name = name;
		this.amount = amount;
	}

	public Bank() {
		super();
	}

	
}
