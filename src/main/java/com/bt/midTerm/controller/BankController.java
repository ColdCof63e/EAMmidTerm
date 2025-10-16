package com.bt.midTerm.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bt.midTerm.models.Bank;
import com.bt.midTerm.serviceInterface.Account;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/bank")
public class BankController {
	
	private final Account acc;
	
	public BankController(Account acc) {
		this.acc = acc;
	}
	
	@PostMapping("/checkDeposit")
	public Mono<Bank> makeCheckPayment(@RequestBody Bank bank) {
		return acc.deposit(bank);
	}
	
	@GetMapping("/checkWithdraw")
	public Flux<Bank> withdrawFromCheck(Bank bank) {
		return acc.withdrawable(bank);
	}
	
	@PostMapping("/savingsDepo")
	public Mono<Bank> makeDeposit(@RequestBody Bank bank) {
		return acc.deposit(bank);
	}
	
	@GetMapping("/withDrawViaSavings")
	public Flux<Bank> getFromSaving(Bank bank) {
		return acc.withdrawable(bank);
	}

}
