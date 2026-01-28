package com.epam.jmp.bank.api.service;

import com.epam.jmp.dto.dto.BankCard;
import com.epam.jmp.dto.dto.BankCardType;
import com.epam.jmp.dto.dto.User;

public interface Bank {
    BankCard createBankCard(User user, BankCardType cardType);
}
