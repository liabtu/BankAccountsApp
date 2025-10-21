package com.example.bankaccountsapp

open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("დეპოზიტი შესრულდა: +$amount ₾")
        } else {
            println("დეპოზიტის თანხა უნდა იყოს დადებითი.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("გატანა შესრულდა: -$amount ₾")
        } else {
            println("გატანა ვერ შესრულდა. ბალანსი არასაკმარისია ან თანხა არასწორია.")
        }
    }

    fun printInfo() {
        println("ანგარიში №$accountNumber | მფლობელი: $ownerName | ბალანსი: ${String.format("%.2f", balance)} ₾")
    }
}
