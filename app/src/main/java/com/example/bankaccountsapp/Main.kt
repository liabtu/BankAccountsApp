package com.example.bankaccountsapp

fun main() {
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    println("\n=== SavingsAccount ===")
    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)
    acc1.printInfo()

    println("\n=== VIPAccount ===")
    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    println("\n=== პოლიმორფიზმი ===")
    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}
