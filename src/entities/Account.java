package entities;

import exception.BusinessException;

public class Account {
    Integer number;
    String holder;
    Double balance;
    Double withdrawLimit;

    public Account() {
    }

    public Account(Integer number, String holder, Double balance, Double withdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }


    // médoto para depositar
    public void deposit(Double amount) {
        balance += amount;

    }

    // médoto para sacar
    public void withdraw(Double amount) {

        if (amount > withdrawLimit) {
            throw  new BusinessException("Erro de Saque: O valor excede o limite de saque.");

        }
        if (amount > balance) {
            throw new BusinessException("Erro de Saque: Saldo insuficiente.");
        }

        balance -= amount;
    }


    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(Double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }


}
