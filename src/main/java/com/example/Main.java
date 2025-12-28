package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cuenta cuenta = new Cuenta(10000, 1234);
        boolean pinCorrecto = false;
        final int CONSULTAR = 1;
        final int DEPOSITAR = 2;
        final int RETIRAR = 3;
        final int SALIR = 4;

        System.out.println("Cajero automatico");

        do {
            System.out.print("Ingresa tu pin: ");
            int pinIngresado = sc.nextInt();

            if (!cuenta.validarPin(pinIngresado)) {
                System.out.println("Pin Incorrecto");
            } else {

                int opcion;

                do {
                    System.out.println("===== MENÚ =====");
                    System.out.println("1. Consultar saldo");
                    System.out.println("2. Depositar dinero");
                    System.out.println("3. Retirar dinero");
                    System.out.println("4. Salir");
                    System.out.print("Seleccione una opción: ");
                    opcion = sc.nextInt();

                    switch (opcion) {
                        case CONSULTAR:
                            System.out.println("Su saldo actual es: " + cuenta.getSaldo());
                            break;

                        case DEPOSITAR:
                            System.out.print("Cuanto quieres depositar? ");
                            double deposito = sc.nextDouble();
                            cuenta.depositar(deposito);
                            break;

                        case RETIRAR:
                            System.out.print("Cuanto quieres depositar? ");
                            double retiro = sc.nextDouble();
                            cuenta.retirar(retiro);
                            break;
                    
                        case SALIR:
                            
                            break;
                    
                        default:
                            break;
                    }

                } while (opcion != 4);

                pinCorrecto = true;
            }
        } while (!pinCorrecto);
        

    }
}