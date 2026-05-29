package com.rewards.rewards_api.service;

import com.rewards.rewards_api.dto.RewardResponse;
import com.rewards.rewards_api.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RewardService {

    public List<RewardResponse> calculateRewards() {

        List<Transaction> transactions = getTransactions();

        Map<Long, List<Transaction>> customerTransactions =
                transactions.stream()
                        .collect(Collectors.groupingBy(Transaction::getCustomerId));

        List<RewardResponse> responses = new ArrayList<>();

        for (Map.Entry<Long, List<Transaction>> entry : customerTransactions.entrySet()) {

            Long customerId = entry.getKey();
            List<Transaction> txns = entry.getValue();

            String customerName = txns.get(0).getCustomerName();

            Map<String, Integer> monthlyRewards = new HashMap<>();

            int totalRewards = 0;

            for (Transaction txn : txns) {

                int points = calculatePoints(txn.getAmount());

                String month =
                        txn.getTransactionDate()
                                .getMonth()
                                .toString();

                monthlyRewards.put(
                        month,
                        monthlyRewards.getOrDefault(month, 0) + points
                );

                totalRewards += points;
            }

            responses.add(
                    new RewardResponse(
                            customerId,
                            customerName,
                            monthlyRewards,
                            totalRewards
                    )
            );
        }

        return responses;
    }

    private int calculatePoints(double amount) {

        int points = 0;

        if (amount > 100) {

            points += (amount - 100) * 2;
            points += 50;

        } else if (amount > 50) {

            points += (amount - 50);
        }

        return points;
    }

    private List<Transaction> getTransactions() {

        return Arrays.asList(

                new Transaction(
                        1L,
                        "Jayaram",
                        120.0,
                        LocalDate.of(2026, 1, 15)
                ),

                new Transaction(
                        1L,
                        "Jayaram",
                        75.0,
                        LocalDate.of(2026, 2, 10)
                ),

                new Transaction(
                        1L,
                        "Jayaram",
                        200.0,
                        LocalDate.of(2026, 3, 5)
                ),

                new Transaction(
                        2L,
                        "Rahul",
                        90.0,
                        LocalDate.of(2026, 1, 12)
                ),

                new Transaction(
                        2L,
                        "Rahul",
                        130.0,
                        LocalDate.of(2026, 2, 18)
                )
        );
    }
}