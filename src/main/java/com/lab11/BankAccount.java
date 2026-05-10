package com.lab11;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * BankAccount — банкны данс.
 * 6 log түвшнийг зориулалтын дагуу ашигласан.
 * Нууц мэдээллийг маскалах шилдэг туршлага хэрэгжүүлсэн.
 */
public class BankAccount {

    // Encapsulation: logger private static final
    private static final Logger logger = LogManager.getLogger(BankAccount.class);

    private String accountId;
    private double balance;

    public BankAccount(String accountId, double initialBalance) {
        // FATAL жишээ: анхны үлдэгдэл сөрөг бол систем ажиллах боломжгүй
        if (initialBalance < 0) {
            logger.fatal("CRITICAL: Дансыг сөрөг үлдэгдэлтэй үүсгэх гэж оролдлоо. Систем зогсоно.");
            throw new IllegalStateException("Дансыг сөрөг үлдэгдэлтэй үүсгэж болохгүй.");
        }
        this.accountId = accountId;
        this.balance   = initialBalance;
        logger.info("Данс үүсгэгдлээ: id={}, balance={}", mask(accountId), initialBalance);
    }

    // ===== DEPOSIT =====
    public void deposit(double amount) {
        logger.trace("deposit() метод руу орлоо: amount={}", amount);

        if (amount < 0) {
            logger.warn("Буруу оролт: amount={} сөрөг байна", amount);
            return;
        }
        if (amount == 0) {
            logger.warn("Буруу оролт: amount=0 байна, гүйлгээ хийгдсэнгүй");
            return;
        }

        logger.debug("Мөнгө хийхийн өмнөх үлдэгдэл: {}", balance);
        balance += amount;
        logger.info("Амжилттай: {} төгрөг хийгдлээ. Шинэ үлдэгдэл={}", amount, balance);

        logger.trace("deposit() методоос гарлаа");
    }

    // ===== WITHDRAW =====
    public void withdraw(double amount) {
        logger.trace("withdraw() метод руу орлоо: amount={}", amount);

        if (amount < 0) {
            logger.warn("Буруу оролт: amount={} сөрөг байна", amount);
            return;
        }
        if (amount == 0) {
            logger.warn("Буруу оролт: amount=0 байна");
            return;
        }

        logger.debug("Мөнгө авахын өмнөх үлдэгдэл: {}", balance);

        if (amount > balance) {
            // ERROR: үлдэгдэлээс их мөнгө авах гэж оролдлоо
            logger.error("Үлдэгдэл хүрэлцэхгүй: авах={}, үлдэгдэл={}. Гүйлгээ цуцлагдлаа.", amount, balance);
            return;
        }

        balance -= amount;
        logger.info("Амжилттай: {} төгрөг авагдлаа. Шинэ үлдэгдэл={}", amount, balance);

        logger.trace("withdraw() методоос гарлаа");
    }

    // ===== GET BALANCE =====
    public double getBalance() {
        logger.trace("getBalance() дуудагдлаа, буцааж байна: {}", balance);
        return balance;
    }

    // ===== ШИЛДЭГ ТУРШЛАГА: маскалах (Алхам 5) =====
    // Нууц мэдээллийг логт бүтнээр бичихгүй
    private static String mask(String s) {
        if (s == null || s.length() < 4) return "***";
        return s.substring(0, 2) + "***" + s.substring(s.length() - 2);
    }
}
