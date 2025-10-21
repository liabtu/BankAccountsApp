package com.example.bankaccountsapp

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("💼 გატანის საკომისიო: $transactionFee ₾")
        } else {
            println("❌ ბალანსი არასაკმარისია საკომისიოს ჩათვლით.")
        }
    }
}
