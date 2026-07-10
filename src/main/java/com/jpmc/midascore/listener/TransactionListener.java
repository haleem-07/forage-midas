package com.jpmc.midascore.listener;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.TransactionRecordRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class TransactionListener {

    private static final String INCENTIVE_URL = "http://localhost:8080/incentive";

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRecordRepository transactionRecordRepository;

    @Autowired
    private RestTemplate restTemplate;

    @KafkaListener(topics = "${general.kafka-topic}", groupId = "midas-group")
    public void listen(Transaction transaction) {
        UserRecord sender = userRepository.findById(transaction.getSenderId());
        UserRecord recipient = userRepository.findById(transaction.getRecipientId());

        if (sender == null || recipient == null) {
            return;
        }

        float amount = transaction.getAmount();

        if (sender.getBalance() < amount) {
            return;
        }

        float incentiveAmount = 0f;
        try {
            Incentive incentive = restTemplate.postForObject(INCENTIVE_URL, transaction, Incentive.class);
            incentiveAmount = (incentive != null) ? incentive.getAmount() : 0f;
        } catch (Exception e) {
            System.out.println("### INCENTIVE CALL FAILED (using 0): " + e.getMessage());
        }

        sender.setBalance(sender.getBalance() - amount);
        recipient.setBalance(recipient.getBalance() + amount + incentiveAmount);

        userRepository.save(sender);
        userRepository.save(recipient);

        transactionRecordRepository.save(new TransactionRecord(sender, recipient, amount, incentiveAmount));

        if (sender.getName().equals("wilbur") || recipient.getName().equals("wilbur")) {
            System.out.println("WILBUR TXN: sender=" + sender.getName() + " balance=" + sender.getBalance()
                    + " | recipient=" + recipient.getName() + " balance=" + recipient.getBalance());
        }
    }
}