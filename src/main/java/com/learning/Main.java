package com.learning;

public class Main {
    public static void main(String[] args) {

        PiggyBank bank1 = new PiggyBank("น้องพอใจ");

        bank1.showMoney();

        bank1.addMoney(20);
        bank1.addMoney(50);
        bank1.addMoney(30);

        bank1.showMoney();
    }
}
