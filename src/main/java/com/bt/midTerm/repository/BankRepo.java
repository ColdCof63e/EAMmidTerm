package com.bt.midTerm.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import com.bt.midTerm.models.Bank;

@Repository
public interface BankRepo extends ReactiveMongoRepository<Bank, String> {

}
