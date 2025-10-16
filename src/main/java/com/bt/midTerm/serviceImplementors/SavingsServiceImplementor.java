package com.bt.midTerm.serviceImplementors;

import org.springframework.stereotype.Service;

import com.bt.midTerm.models.Bank;
import com.bt.midTerm.repository.BankRepo;
import com.bt.midTerm.serviceInterface.Account;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class SavingsServiceImplementor implements Account {
	
	private BankRepo bankRepo;
	
	public SavingsServiceImplementor(BankRepo bankRepo) {
		this.bankRepo = bankRepo;
	}

	@Override
	public Mono<Bank> deposit(Bank bnk) {
		// TODO Auto-generated method stub
		return bankRepo.save(bnk);
	}

	@Override
	public Flux<Bank> withdrawable(Bank bnk) {
		// TODO Auto-generated method stub
		return bankRepo.findAll();
	}

}
