package com.example;

import java.util.ArrayList;

public class Cuenta {
    private int numeroCuenta;
    private double saldo;
    private int pin;

    public Cuenta(int numeroCuenta, int pin, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.pin = pin;
        this.saldo = saldo;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public int getPin() {
        return pin;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double deposito) {
        if (deposito > 0) {
            saldo += deposito;
            System.out.println("Monto agregado.");
            System.out.println("El saldo actual es de: " + saldo);
        } else {
            System.out.println("Monto invalido.");
        }
    }

    public void retirar(double retiro) {
        if (retiro <= 0) {
            System.out.println("-------------------------------------------");
            System.out.println("Monto invalido.");
        } else if (retiro > saldo) {
            System.out.println("-------------------------------------------");
            System.out.println("Saldo insuficiente.");
            System.out.println("El saldo actual es de: " + saldo);
        } else {
            saldo -= retiro;
            System.out.println("-------------------------------------------");
            System.out.println("Monto retirado.");
            System.out.println("El saldo actual es de: " + saldo);
        }
    }
}
