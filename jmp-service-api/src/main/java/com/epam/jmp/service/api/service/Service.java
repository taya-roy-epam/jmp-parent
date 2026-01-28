package com.epam.jmp.service.api.service;

import com.epam.jmp.dto.dto.BankCard;
import com.epam.jmp.dto.dto.Subscription;
import com.epam.jmp.dto.dto.User;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public interface Service {

    void subscribe(BankCard bankCard);

    Optional<Subscription> getSubscriptionByBankCardNumber(String cardNumber);

    List<User> getAllUsers();

    List<Subscription> getAllSubscriptionsByCondition(Predicate<Subscription> condition);

    default double getAverageUsersAge() {
        return getAllUsers().stream()
                .mapToDouble(user -> {
                    LocalDate birthday = user.getBirthday();
                    LocalDate today = LocalDate.now();
                    return Period.between(birthday, today).getYears();
                })
                .average()
                .orElse(0);
    }

    static boolean isPayableUser(User user) {
        return Period.between(user.getBirthday(), LocalDate.now()).getYears() >= 18;
    }

}
