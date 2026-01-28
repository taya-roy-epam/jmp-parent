package com.epam.jmp.app;

import com.epam.jmp.dto.dto.BankCard;
import com.epam.jmp.dto.dto.Subscription;
import com.epam.jmp.dto.dto.User;
import com.epam.jmp.service.api.service.Service;
import com.epam.jmp.service.impl.impl.ServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;

public class App {

    public static void main(String[] args) {

        Service service = new ServiceImpl();

        User user1 = new User("Alice", "Smith", LocalDate.of(1990, 5, 10));
        User user2 = new User("Bob", "Johnson", LocalDate.of(1985, 12, 20));
        User user3 = new User("Taya", "Roy", LocalDate.of(1992, 10, 31));

        BankCard card1 = new BankCard("1111-2222-3333-4444", user1);
        BankCard card2 = new BankCard("5555-6666-7777-8888", user2);
        BankCard card3 = new BankCard("1234-5678-9012-3456", user3);

        service.subscribe(card1);
        service.subscribe(card2);
        service.subscribe(card3);

        Predicate<Subscription> activeCondition =
                s -> !s.getStartDate().isBefore(LocalDate.now());

        List<Subscription> activeSubscriptions =
                service.getAllSubscriptionsByCondition(activeCondition);

        System.out.println("Active Subscriptions:");
        activeSubscriptions.forEach(System.out::println);

        Predicate<Subscription> recentCondition =
                s -> s.getStartDate().isAfter(LocalDate.of(2026, 1, 1));

        List<Subscription> recentSubscriptions =
                service.getAllSubscriptionsByCondition(recentCondition);

        System.out.println("\nRecent Subscriptions:");
        recentSubscriptions.forEach(System.out::println);

        String bankCardNumber = "1234-5678-9012-3456";

        Predicate<Subscription> bankCardCondition =
                s -> bankCardNumber.equals(s.getBankcard());

        List<Subscription> bankCardSubscriptions =
                service.getAllSubscriptionsByCondition(bankCardCondition);

        System.out.println("\nSubscriptions for bank card " + bankCardNumber + ":");
        bankCardSubscriptions.forEach(System.out::println);
    }
}
