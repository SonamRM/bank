package com.banking.bank.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class FundTransferDTO {
    private int amount;
    private int fromAccount;
    private int toAccount;

}
