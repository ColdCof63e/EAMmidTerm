package com.bt.midTerm.serviceInterface;

import com.bt.midTerm.models.Bank;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface Account {
	
	public Mono<Bank> deposit(Bank bnk);
	public Flux<Bank> withdrawable(Bank bnk);
//	public void updateBalance(double newBalance);

}
