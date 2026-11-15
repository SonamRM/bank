package com.banking.bank.repository;

import com.banking.bank.entity.TransactionsDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionsRepository extends JpaRepository<TransactionsDetails, Integer> {
    @Query(value = "SELECT * FROM transaction_details where account_no=:accountNo", nativeQuery = true)
    List<TransactionsDetails> findByTransactionIdAccountNo(@Param("accountNo") int accountNo);

}
