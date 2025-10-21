package com.example.bankaccountsapp

class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("❌ გატანა შეზღუდულია: ლიმიტი 500 ₾ თითო ტრანზაქციაზე.")
        } else {
            super.withdraw(amount)
        }
    }
}
