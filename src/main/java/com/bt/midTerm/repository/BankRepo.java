package com.bt.midTerm.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.bt.midTerm.models.Bank;

public interface BankRepo extends ReactiveMongoRepository<Bank, String> {

}
