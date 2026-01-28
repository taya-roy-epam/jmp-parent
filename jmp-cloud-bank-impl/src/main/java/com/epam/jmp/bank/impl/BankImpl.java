package com.epam.jmp.bank.impl;

import com.epam.jmp.bank.api.service.Bank;
import com.epam.jmp.dto.dto.*;

import java.util.UUID;

import java.util.Map;

public class BankImpl implements Bank {

    // Map BankCardType to constructors using BiFunction<String, User, BankCard>
    private static final Map<BankCardType, TriFunction<String, User, Double, BankCard>> cardCreator =
            Map.of(
                    BankCardType.CREDIT, CreditBankCard::new,
                    BankCardType.DEBIT, DebitBankCard::new
            );

    @Override
    public BankCard createBankCard(User user, BankCardType cardType) {
        var number = UUID.randomUUID().toString();
        // Call constructor via method reference, using 0.0 as initial credit/balance
        return cardCreator.get(cardType).apply(number, user, 0.0);
    }

    // TriFunction interface because constructors need 3 arguments
    @FunctionalInterface
    interface TriFunction<A, B, C, R> {
        R apply(A a, B b, C c);
    }
}

