package com.example;

public class Cuenta {
    private double saldo;
    private double pin;

    public Cuenta(double saldoInicial, int pin) {
        this.saldo = saldoInicial;
        this.pin = pin;
    }

    public boolean validarPin(int pinIngresado) {
        return this.pin == pinIngresado;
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
            System.out.println("Monto invalido.");
        } else if (retiro > saldo) {
            System.out.println("Saldo insuficiente.");
            System.out.println("El saldo actual es de: " + saldo);
        } else {
            saldo -= retiro;
            System.out.println("Monto retirado.");
            System.out.println("El saldo actual es de: " + saldo);
        }
    }
}
