package com.epam.jmp.service.impl.impl;

import com.epam.jmp.dto.dto.BankCard;
import com.epam.jmp.dto.dto.Subscription;
import com.epam.jmp.dto.dto.User;
import com.epam.jmp.service.impl.exception.SubscriptionNotFoundException;
import com.epam.jmp.service.api.service.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class ServiceImpl implements Service {

    private final List<Subscription> subscriptions = new ArrayList<>();
    private final List<User> users = new ArrayList<>();

    @Override
    public void subscribe(BankCard bankCard) {
        var subscription = new Subscription(bankCard.getNumber(), LocalDate.now());
        subscriptions.add(subscription);

        User user = bankCard.getUser();
        if (!users.contains(user)) {
            users.add(user);
        }
    }

    @Override
    public Optional<Subscription> getSubscriptionByBankCardNumber(String cardNumber) {
        return subscriptions.stream()
                .filter(s -> s.getBankcard().equals(cardNumber))
                .findFirst();
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public Subscription getSubscription(String cardNumber) {
        return getSubscriptionByBankCardNumber(cardNumber)
                .orElseThrow(() ->
                        new SubscriptionNotFoundException(
                                "Subscription not found for card: " + cardNumber));
    }

    @Override
    public List<Subscription> getAllSubscriptionsByCondition(Predicate<Subscription> condition) {
        return subscriptions.stream()
                .filter(condition)
                .collect(Collectors.toList());
    }

}
